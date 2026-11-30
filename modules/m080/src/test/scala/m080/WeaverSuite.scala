package m080

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m080 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
