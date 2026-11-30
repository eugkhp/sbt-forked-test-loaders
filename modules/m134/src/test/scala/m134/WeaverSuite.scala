package m134

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m134 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
