package m096

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m096 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
