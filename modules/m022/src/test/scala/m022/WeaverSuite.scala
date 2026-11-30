package m022

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m022 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
