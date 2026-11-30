package m086

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m086 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
