package m020

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m020 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
