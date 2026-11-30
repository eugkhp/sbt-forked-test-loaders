package m107

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m107 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
