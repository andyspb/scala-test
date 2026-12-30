package algorithm

import org.scalatest.funsuite.AnyFunSuite

class SortLinkedListSpec extends AnyFunSuite {
  test("orders list values") {
    assert(SortLinkedList.sort(List(3, 1, 2, 2)) == List(1, 2, 2, 3))
    assert(SortLinkedList.sort(List.empty[Int]).isEmpty)
  }
}
