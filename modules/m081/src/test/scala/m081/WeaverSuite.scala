package m081

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m081 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
