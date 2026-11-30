package m031

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m031 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
