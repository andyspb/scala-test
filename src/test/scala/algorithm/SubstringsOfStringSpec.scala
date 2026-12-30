package algorithm

import org.scalatest.funsuite.AnyFunSuite

class SubstringsOfStringSpec extends AnyFunSuite {
  test("returns every non-empty contiguous substring") {
    assert(
      SubstringsOfString.substrings("abc") == Vector("a", "ab", "abc", "b", "bc", "c")
    )
    assert(SubstringsOfString.substrings("").isEmpty)
  }
}
