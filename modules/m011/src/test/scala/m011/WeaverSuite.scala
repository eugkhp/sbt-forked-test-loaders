package m011

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m011 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
