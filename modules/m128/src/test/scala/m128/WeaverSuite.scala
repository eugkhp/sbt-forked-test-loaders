package m128

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m128 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
