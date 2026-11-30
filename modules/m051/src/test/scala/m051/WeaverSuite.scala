package m051

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m051 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
