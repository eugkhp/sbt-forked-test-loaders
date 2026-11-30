package m035

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m035 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
