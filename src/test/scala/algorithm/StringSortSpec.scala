package algorithm

import org.scalatest.funsuite.AnyFunSuite

class StringSortSpec extends AnyFunSuite {
  test("orders characters") {
    assert(StringSort.sort("dcba") == "abcd")
  }
}
