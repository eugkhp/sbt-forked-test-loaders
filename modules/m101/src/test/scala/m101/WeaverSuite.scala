package m101

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m101 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
