package m144

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m144 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
