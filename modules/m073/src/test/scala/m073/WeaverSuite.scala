package m073

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m073 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
