package m029

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m029 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
