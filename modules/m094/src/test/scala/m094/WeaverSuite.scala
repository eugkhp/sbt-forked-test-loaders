package m094

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m094 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
