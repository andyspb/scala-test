package algorithm

import org.scalatest.funsuite.AnyFunSuite

class DuplicateCharactersSpec extends AnyFunSuite {
  test("returns counts only for repeated characters") {
    assert(DuplicateCharacters.counts("banana") == Map('a' -> 3, 'n' -> 2))
    assert(DuplicateCharacters.counts("abc").isEmpty)
  }
}
