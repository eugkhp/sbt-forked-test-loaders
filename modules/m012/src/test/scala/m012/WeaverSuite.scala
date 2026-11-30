package m012

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m012 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
