package m113

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m113 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
