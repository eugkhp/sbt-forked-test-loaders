package m084

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m084 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
