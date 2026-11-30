package m003

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m003 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
