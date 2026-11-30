package m049

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m049 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
