package m123

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m123 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
