package m069

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m069 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
