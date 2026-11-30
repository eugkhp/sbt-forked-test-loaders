package m135

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m135 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
