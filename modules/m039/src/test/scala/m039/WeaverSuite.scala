package m039

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m039 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
