package m038

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m038 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
