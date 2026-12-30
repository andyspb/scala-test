package algorithm

import org.scalatest.funsuite.AnyFunSuite

class SelectionSortSpec extends AnyFunSuite {
  test("orders values and handles empty input") {
    assert(SelectionSort.selectionSort(Seq(5, 1, 4, 2, 8, 2)) == Vector(1, 2, 2, 4, 5, 8))
    assert(SelectionSort.selectionSort(Seq.empty[Int]).isEmpty)
  }
}
