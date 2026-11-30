package m014

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m014 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
