package m116

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m116 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
