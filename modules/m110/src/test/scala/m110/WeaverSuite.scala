package m110

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m110 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
