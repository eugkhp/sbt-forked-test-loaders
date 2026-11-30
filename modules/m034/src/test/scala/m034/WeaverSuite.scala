package m034

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m034 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
