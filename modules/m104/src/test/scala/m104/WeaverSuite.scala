package m104

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m104 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
