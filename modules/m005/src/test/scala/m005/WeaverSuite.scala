package m005

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m005 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
