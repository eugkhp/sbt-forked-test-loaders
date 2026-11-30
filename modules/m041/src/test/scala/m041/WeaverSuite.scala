package m041

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m041 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
