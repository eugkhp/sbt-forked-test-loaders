package m067

import cats.effect.IO
import weaver.SimpleIOSuite

object WeaverSuite extends SimpleIOSuite {
  test("m067 weaver") {
    IO(expect(1 + 1 == 2))
  }
}
