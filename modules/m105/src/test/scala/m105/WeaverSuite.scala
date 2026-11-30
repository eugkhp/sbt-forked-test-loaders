package m105

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m105 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
