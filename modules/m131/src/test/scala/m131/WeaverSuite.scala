package m131

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m131 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
