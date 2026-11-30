package m109

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m109 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
