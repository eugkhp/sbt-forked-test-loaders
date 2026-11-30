package m083

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m083 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
