package m004

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m004 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
