package m009

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m009 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
