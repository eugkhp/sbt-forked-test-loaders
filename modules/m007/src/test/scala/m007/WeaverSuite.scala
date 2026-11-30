package m007

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m007 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
