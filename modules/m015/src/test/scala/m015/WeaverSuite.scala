package m015

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m015 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
