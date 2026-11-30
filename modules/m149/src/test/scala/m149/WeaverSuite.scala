package m149

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m149 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
