package m145

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m145 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
