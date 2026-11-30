package m143

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m143 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
