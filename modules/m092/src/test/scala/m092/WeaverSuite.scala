package m092

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m092 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
