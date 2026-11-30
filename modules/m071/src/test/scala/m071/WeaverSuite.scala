package m071

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m071 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
