package m010

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m010 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
