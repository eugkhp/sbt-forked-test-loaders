package m129

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m129 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
