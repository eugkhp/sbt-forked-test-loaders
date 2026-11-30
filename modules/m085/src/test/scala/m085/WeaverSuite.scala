package m085

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m085 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
