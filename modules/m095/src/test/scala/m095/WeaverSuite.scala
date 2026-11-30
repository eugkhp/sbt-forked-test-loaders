package m095

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m095 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
