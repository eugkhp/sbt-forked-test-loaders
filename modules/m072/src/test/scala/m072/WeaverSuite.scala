package m072

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m072 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
