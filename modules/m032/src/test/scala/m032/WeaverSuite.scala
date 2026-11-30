package m032

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m032 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
