package m119

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m119 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
