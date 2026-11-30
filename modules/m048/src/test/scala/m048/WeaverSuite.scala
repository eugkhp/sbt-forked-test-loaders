package m048

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m048 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
