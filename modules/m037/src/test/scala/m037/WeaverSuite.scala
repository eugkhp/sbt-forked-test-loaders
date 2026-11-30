package m037

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m037 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
