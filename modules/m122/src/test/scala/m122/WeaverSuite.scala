package m122

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m122 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
