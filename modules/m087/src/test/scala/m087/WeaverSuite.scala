package m087

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m087 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
