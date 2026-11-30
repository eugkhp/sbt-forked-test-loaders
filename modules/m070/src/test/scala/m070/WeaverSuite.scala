package m070

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m070 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
