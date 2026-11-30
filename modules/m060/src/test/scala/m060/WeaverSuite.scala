package m060

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m060 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
