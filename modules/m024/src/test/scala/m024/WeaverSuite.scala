package m024

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m024 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
