package m103

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m103 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
