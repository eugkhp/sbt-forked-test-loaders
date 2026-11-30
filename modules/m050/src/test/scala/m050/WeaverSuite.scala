package m050

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m050 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
