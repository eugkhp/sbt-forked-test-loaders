package m130

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m130 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
