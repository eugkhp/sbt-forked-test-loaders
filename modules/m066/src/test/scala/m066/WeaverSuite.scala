package m066

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m066 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
