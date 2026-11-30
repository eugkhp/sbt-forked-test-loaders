package m078

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m078 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
