package m132

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m132 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
