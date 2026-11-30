package m139

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m139 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
