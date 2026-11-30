package m099

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m099 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
