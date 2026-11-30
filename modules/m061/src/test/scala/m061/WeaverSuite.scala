package m061

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m061 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
