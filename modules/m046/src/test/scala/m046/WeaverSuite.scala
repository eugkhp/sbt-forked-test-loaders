package m046

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m046 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
