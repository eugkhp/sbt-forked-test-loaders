package m002

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m002 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
