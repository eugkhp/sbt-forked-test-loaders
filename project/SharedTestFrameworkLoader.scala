import java.io.File
import java.net.URLClassLoader
import java.util.concurrent.ConcurrentHashMap
import java.util.zip.ZipFile

import sbt._
import sbt.librarymanagement.ConfigRef
import sbt.librarymanagement.UpdateReport

/** One class loader, shared by every project's `Test / testLoader`, for instantiating test
  * frameworks when tests are forked.
  *
  * With `Test / fork := true`, sbt's own JVM uses `testLoader` only to instantiate the frameworks
  * and their runners: discovery reads their fingerprints, and the fork gets their class names and
  * arguments. The shared loader gets each project's dependency jars, one jar per artifact (the
  * first project to bring an artifact decides its version). sbt closes whatever `testLoader`
  * returns, so projects get a wrapper that cannot be closed. A project whose framework is not in
  * a dependency jar, or fails to instantiate from the shared loader, keeps sbt's loader.
  */
object SharedTestFrameworkLoader {
  final private class Growing(parent: ClassLoader) extends URLClassLoader(Array.empty, parent) {
    private val artifacts = new ConcurrentHashMap[(String, String), java.lang.Boolean]()
    def add(artifact: (String, String), jars: Seq[File]): Unit =
      if (artifacts.putIfAbsent(artifact, java.lang.Boolean.TRUE) == null)
        jars.foreach(jar => addURL(jar.toURI.toURL))
  }
  final private class Unclosable(shared: ClassLoader) extends ClassLoader(shared)

  private lazy val shared = new Growing(classOf[sbt.testing.Framework].getClassLoader)
  private lazy val unclosable = new Unclosable(shared)
  private val instantiable = new ConcurrentHashMap[String, java.lang.Boolean]()
  private val jarEntries = new ConcurrentHashMap[(String, Long, Long, String), java.lang.Boolean]()

  private def defines(entry: File, className: String): Boolean = {
    val path = className.replace('.', '/') + ".class"
    if (entry.isDirectory) new File(entry, path).isFile
    else if (!entry.isFile) false
    else
      // Not only *.jar: sbt 2 can put a content-addressed cache file on the classpath.
      jarEntries
        .computeIfAbsent(
          (entry.getPath, entry.lastModified, entry.length, path),
          _ =>
            try {
              val zip = new ZipFile(entry)
              try java.lang.Boolean.valueOf(zip.getEntry(path) != null)
              finally zip.close()
            }
            catch { case _: java.io.IOException => java.lang.Boolean.FALSE },
        )
        .booleanValue
  }

  /** The shared loader with this module's dependency jars added, or None to keep sbt's own loader:
    * when a framework on the classpath is not in a dependency jar (a project's own framework), or
    * one fails to instantiate from the shared loader.
    */
  def forModule(
      classpath: Seq[File],
      scalaLibraryJars: Seq[File],
      report: UpdateReport,
      configuration: String,
      frameworks: Seq[TestFramework],
      module: String,
      log: Logger,
    ): Option[ClassLoader] = {
    def keep(reason: String): Option[ClassLoader] = {
      log.debug(s"$module keeps sbt's test loader: $reason")
      None
    }
    val present = frameworks
      .flatMap(_.implClassNames)
      .distinct
      .filter(name => classpath.exists(defines(_, name)))
    if (present.isEmpty)
      keep("no test framework on the classpath")
    else
      report
        .configuration(ConfigRef(configuration))
        .fold(keep(s"no $configuration update report")) { config =>
          val artifacts = config
            .modules
            .filterNot(_.evicted)
            .map(m =>
              (m.module.organization, m.module.name) ->
                m.artifacts.map(_._2).filter(_.isFile)
            )
          val dependencyJars = artifacts.flatMap(_._2) ++ scalaLibraryJars
          if (!present.forall(name => dependencyJars.exists(defines(_, name))))
            keep(s"a framework is outside the dependency jars: ${present.mkString(", ")}")
          else {
            scalaLibraryJars.foreach(jar => shared.add(("scala-library", jar.getName), Seq(jar)))
            artifacts.foreach { case (artifact, jars) => shared.add(artifact, jars) }
            if (present.forall(canInstantiate(_, log))) Some(unclosable)
            else keep("a framework failed to instantiate")
          }
        }
  }

  private def canInstantiate(name: String, log: Logger): Boolean =
    instantiable
      .computeIfAbsent(
        name,
        _ =>
          // A missing class surfaces as a LinkageError, which scala.util.Try would rethrow.
          try {
            Class.forName(name, true, shared).getDeclaredConstructor().newInstance() match {
              case framework: sbt.testing.Framework =>
                framework.fingerprints()
                // sbt reads the fingerprints by reflection, which links every method signature.
                framework.getClass.getMethods
              case _ => () // an old org.scalatools framework
            }
            java.lang.Boolean.TRUE
          }
          catch {
            case e: Throwable =>
              log.warn(
                s"Shared test framework loader cannot instantiate $name, keeping sbt's loader: $e"
              )
              java.lang.Boolean.FALSE
          },
      )
      .booleanValue
}
