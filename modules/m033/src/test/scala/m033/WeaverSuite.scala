package m033

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m033 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
