package m062

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m062 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
