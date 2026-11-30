package m124

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m124 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
