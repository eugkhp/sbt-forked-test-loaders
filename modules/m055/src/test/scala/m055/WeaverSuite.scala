package m055

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m055 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
