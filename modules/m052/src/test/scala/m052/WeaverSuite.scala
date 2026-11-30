package m052

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m052 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
