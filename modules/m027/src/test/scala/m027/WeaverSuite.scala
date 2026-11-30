package m027

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m027 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
