package m126

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m126 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
