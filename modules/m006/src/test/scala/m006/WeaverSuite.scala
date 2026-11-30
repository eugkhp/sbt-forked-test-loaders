package m006

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m006 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
