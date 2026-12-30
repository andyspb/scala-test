package algorithm

import org.scalatest.funsuite.AnyFunSuite

class AnagramSpec extends AnyFunSuite {
  test("compares letters without case or whitespace") {
    assert(Anagram.isAnagram("Dormitory", "Dirty room"))
    assert(!Anagram.isAnagram("Scala", "Cats"))
  }
}
