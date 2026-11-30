package m056

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m056 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
