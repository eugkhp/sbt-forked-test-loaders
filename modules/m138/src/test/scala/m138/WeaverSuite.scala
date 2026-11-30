package m138

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m138 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
