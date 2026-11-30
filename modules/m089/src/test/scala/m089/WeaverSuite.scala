package m089

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m089 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
