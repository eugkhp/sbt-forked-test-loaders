import java.lang.management.ManagementFactory
import java.nio.file.{ Files, Path, Paths }
import javax.management.ObjectName

import scala.jdk.CollectionConverters.*

import sbt.*
import sbt.Keys.*

/** Samples the sbt JVM while a command runs.
  *
  * `sampleStart` starts a daemon thread; every 3 s it takes a class histogram of live objects
  * (which runs a full GC) and records:
  *   - how many copies of each test framework class are loaded (one histogram row per class
  *     loader that defined it);
  *   - live `java.util.zip.Inflater`s (each open jar holds one);
  *   - metaspace used, loaded classes, and RSS.
  *
  * `sampleStop` stops it and prints the maxima to the log and to `target/loader-sample.txt`.
  */
object LoaderSampler extends AutoPlugin {
  override def trigger = allRequirements

  private val frameworkClasses =
    Seq("weaver.framework.CatsEffect", "org.scalatest.tools.Framework")

  final private case class Sample(
      frameworkCopies: Map[String, Int],
      inflaters: Long,
      metaspaceMb: Long,
      loadedClasses: Int,
      rssMb: Long,
  )

  @volatile private var running = false
  @volatile private var samples = Vector.empty[Sample]
  private var thread: Thread = null

  private val row = """^\s*\d+:\s+(\d+)\s+\d+\s+(\S+).*$""".r

  private def histogram(): String =
    ManagementFactory
      .getPlatformMBeanServer
      .invoke(
        new ObjectName("com.sun.management:type=DiagnosticCommand"),
        "gcClassHistogram",
        Array[AnyRef](Array.empty[String]),
        Array(classOf[Array[String]].getName),
      )
      .asInstanceOf[String]

  private def rssMb(): Long = {
    val status = Paths.get("/proc/self/status")
    if (!Files.exists(status)) -1L
    else
      Files
        .readAllLines(status)
        .asScala
        .collectFirst {
          case l if l.startsWith("VmRSS:") => l.split("\\s+")(1).toLong / 1024
        }
        .getOrElse(-1L)
  }

  private def sample(): Sample = {
    val rows = histogram().linesIterator.collect { case row(n, cls) => cls -> n.toLong }.toSeq
    val metaspace = ManagementFactory
      .getMemoryPoolMXBeans
      .asScala
      .find(_.getName == "Metaspace")
      .map(_.getUsage.getUsed / (1024 * 1024))
      .getOrElse(-1L)
    Sample(
      frameworkClasses.map(c => c -> rows.count(_._1 == c)).toMap,
      rows.collect { case ("java.util.zip.Inflater", n) => n }.sum,
      metaspace,
      ManagementFactory.getClassLoadingMXBean.getLoadedClassCount,
      rssMb(),
    )
  }

  private def report(): String = {
    val s = samples
    if (s.isEmpty) "no samples"
    else {
      def max[A: Ordering](f: Sample => A): A = s.map(f).max
      val frameworks = frameworkClasses
        .map(c => s"  max copies of $c: ${max(_.frameworkCopies(c))}")
        .mkString("\n")
      s"""samples: ${s.size}
         |$frameworks
         |  max live java.util.zip.Inflater: ${max(_.inflaters)}
         |  max metaspace used: ${max(_.metaspaceMb)} MB
         |  max loaded classes: ${max(_.loadedClasses)}
         |  max RSS: ${max(_.rssMb)} MB
         |  baseline at start: ${s.head}""".stripMargin
    }
  }

  private val start = Command.command("sampleStart") { state =>
    samples = Vector.empty
    running = true
    thread = new Thread(
      () =>
        while (running) {
          samples = samples :+ sample()
          Thread.sleep(3000)
        },
      "loader-sampler",
    )
    thread.setDaemon(true)
    thread.start()
    state
  }

  private val stop = Command.command("sampleStop") { state =>
    running = false
    thread.join()
    samples = samples :+ sample()
    val text = report()
    state.log.info(s"loader sampler:\n$text")
    val out = Paths.get("target", "loader-sample.txt")
    Files.createDirectories(out.getParent)
    Files.writeString(out, text + "\n")
    state
  }

  override def globalSettings: Seq[Setting[?]] = Seq(commands ++= Seq(start, stop))
}
