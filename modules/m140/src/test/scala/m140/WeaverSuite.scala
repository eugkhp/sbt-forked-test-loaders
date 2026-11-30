package m140

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m140 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
