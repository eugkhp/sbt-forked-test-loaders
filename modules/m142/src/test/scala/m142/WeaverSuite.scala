package m142

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m142 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
