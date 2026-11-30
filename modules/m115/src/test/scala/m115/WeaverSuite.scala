package m115

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m115 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
