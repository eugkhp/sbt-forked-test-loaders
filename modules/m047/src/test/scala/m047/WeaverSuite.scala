package m047

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m047 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
