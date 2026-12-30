package algorithm

import org.scalatest.funsuite.AnyFunSuite

class MergeArraysSpec extends AnyFunSuite {
  test("merges two sorted sequences") {
    assert(
      MergeArrays.mergeSorted(Seq(1, 4, 7), Seq(2, 3, 8)) == Vector(1, 2, 3, 4, 7, 8)
    )
    assert(MergeArrays.mergeSorted(Seq.empty[Int], Seq(1, 2)) == Vector(1, 2))
  }
}
