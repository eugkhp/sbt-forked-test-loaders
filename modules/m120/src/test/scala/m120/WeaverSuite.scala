package m120

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m120 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
