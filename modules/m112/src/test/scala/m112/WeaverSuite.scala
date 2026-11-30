package m112

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m112 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
