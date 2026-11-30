package m148

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m148 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
