package algorithm

import org.scalatest.funsuite.AnyFunSuite

class BinarySearchSpec extends AnyFunSuite {
  test("finds a value and reports a missing value") {
    val values = Vector(1, 2, 2, 4, 5, 8)

    assert(BinarySearch.binarySearch(values, 4) == 3)
    assert(BinarySearch.binarySearch(values, 7) == -1)
    assert(BinarySearch.binarySearch(Seq.empty, 7) == -1)
  }
}
