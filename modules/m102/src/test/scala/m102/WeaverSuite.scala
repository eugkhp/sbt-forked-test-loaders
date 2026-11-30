package m102

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m102 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
