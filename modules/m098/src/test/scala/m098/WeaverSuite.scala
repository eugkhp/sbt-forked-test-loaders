package m098

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m098 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
