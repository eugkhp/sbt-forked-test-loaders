package m045

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m045 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
