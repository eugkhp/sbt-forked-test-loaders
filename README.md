# Forked tests: one test-framework loader per project in the sbt JVM

Reproduction for [sbt/sbt#10035](https://github.com/sbt/sbt/issues/10035).

The build has N identical subprojects (default 150). Each depends on cats-effect, fs2, circe and
http4s, and has one weaver suite and one ScalaTest suite. Tests are forked (`Test / fork := true`).
sbt 2.1.2, Scala 3.9.0, JDK 25.

## Run

```sh
python3 gen.py 150        # optional: regenerate with another project count
sbt --batch "Test/compile; sampleStart; test; sampleStop"
SHARED_LOADER=true sbt --batch "Test/compile; sampleStart; test; sampleStop"   # workaround
```

`sampleStart` / `sampleStop` ([project/LoaderSampler.scala](project/LoaderSampler.scala)) sample
the sbt JVM every 3 s during `test` with a live class histogram and print the maxima:

- copies of `weaver.framework.CatsEffect` and `org.scalatest.tools.Framework` (one histogram row
  per class loader that defined the class);
- live `java.util.zip.Inflater`s (one per open jar);
- metaspace used, loaded classes, RSS.

The [repro workflow](.github/workflows/repro.yml) runs both arms for 50 and 150 projects on
`ubuntu-latest`; each job's summary has the numbers.

## Expected

The tests run in forked JVMs, so the sbt JVM needs each framework only for its fingerprints, its
class name and the runner's arguments. It should hold a constant number of framework copies (one
per distinct framework jar set, here 1 weaver + 1 ScalaTest), and its metaspace and open jars should
not grow with the number of projects.

## Actual

The sbt JVM instantiates each framework once per project, from a class loader over that project's
whole test classpath, and every loader opens its own copy of every jar it touches.

[Run 46427497174](https://github.com/eugkhp/sbt-forked-test-loaders/actions/runs/46427497174)
(`ubuntu-latest`, 4 cores, sbt heap fixed at 4 GB), maxima during `test`:

| projects | `Test / testLoader` | weaver copies | ScalaTest copies | metaspace | loaded classes |
|---:|---|---:|---:|---:|---:|
| 50 | sbt's | 50 | 50 | 411 MB | 51,146 |
| 50 | shared | 1 | 1 | 193 MB | 29,314 |
| 150 | sbt's | 150 | 150 | 910 MB | 98,096 |
| 150 | shared | 1 | 1 | 197 MB | 29,404 |

Every project's framework copies are alive at the same time, and each adds about 4.8 MB of
metaspace and 470 classes, for two one-line suites on a ~90-jar classpath. All 300 suites passed in
both arms at 150 projects. The live `Inflater` count here is dominated by what `Test/compile`
left behind, so it is not a clean signal in this repro; on a real build with larger classpaths we
saw 115-213k.

## Workaround

`SHARED_LOADER=true` sets `Test / testLoader` to one shared loader
([project/SharedTestFrameworkLoader.scala](project/SharedTestFrameworkLoader.scala)) that gets each
project's dependency jars once and cannot be closed by sbt. The same suites run.
