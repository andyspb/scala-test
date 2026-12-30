package algorithm

import org.scalatest.funsuite.AnyFunSuite

class QuickSortSpec extends AnyFunSuite {
  test("orders values including duplicates") {
    assert(QuickSort.quickSort(Seq(5, 1, 4, 2, 8, 2)) == Vector(1, 2, 2, 4, 5, 8))
    assert(QuickSort.quickSort(Seq.empty[Int]).isEmpty)
  }
}
