package algorithm

import org.scalatest.funsuite.AnyFunSuite

class FirstNonRepeatedCharacterSpec extends AnyFunSuite {
  test("finds the first unique character") {
    assert(FirstNonRepeatedCharacter.find("swiss").contains('w'))
    assert(FirstNonRepeatedCharacter.find("aabb").isEmpty)
  }
}
