package m054

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m054 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
