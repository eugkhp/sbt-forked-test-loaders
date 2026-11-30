package m065

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m065 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
