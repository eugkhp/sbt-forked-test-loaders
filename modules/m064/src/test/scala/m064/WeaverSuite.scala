package m064

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m064 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
