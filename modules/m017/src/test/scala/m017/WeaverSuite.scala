package m017

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m017 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
