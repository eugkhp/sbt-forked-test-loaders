package m088

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m088 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
