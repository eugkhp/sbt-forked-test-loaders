package m028

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m028 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
