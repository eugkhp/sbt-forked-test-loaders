package m008

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m008 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
