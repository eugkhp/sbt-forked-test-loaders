package m026

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m026 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
