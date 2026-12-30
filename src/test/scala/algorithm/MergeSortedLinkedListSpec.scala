package algorithm

import org.scalatest.funsuite.AnyFunSuite

class MergeSortedLinkedListSpec extends AnyFunSuite {
  test("merges sorted input lists") {
    assert(MergeSortedLinkedList.mergeSortedLists(List(1, 4), List(2, 3)) == List(1, 2, 3, 4))
    assert(MergeSortedLinkedList.mergeSortedLists(List.empty[Int], List(2)) == List(2))
  }
}
