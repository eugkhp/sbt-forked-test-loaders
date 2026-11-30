package m058

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m058 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
