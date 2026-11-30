package m042

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m042 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
