package m147

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m147 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
