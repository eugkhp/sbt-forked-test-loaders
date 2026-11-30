package m121

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m121 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
