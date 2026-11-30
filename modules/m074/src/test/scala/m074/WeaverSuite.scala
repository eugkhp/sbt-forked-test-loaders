package m074

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m074 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
