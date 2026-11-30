package m021

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m021 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
