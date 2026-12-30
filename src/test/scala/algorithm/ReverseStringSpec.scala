package algorithm

import org.scalatest.funsuite.AnyFunSuite

class ReverseStringSpec extends AnyFunSuite {
  test("reverses characters") {
    assert(ReverseString.reverse("scala") == "alacs")
    assert(ReverseString.reverse("").isEmpty)
  }
}
