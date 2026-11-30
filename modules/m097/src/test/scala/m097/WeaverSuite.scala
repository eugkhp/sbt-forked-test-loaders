package m097

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m097 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
