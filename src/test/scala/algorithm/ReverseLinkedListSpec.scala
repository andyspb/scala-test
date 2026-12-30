package algorithm

import org.scalatest.funsuite.AnyFunSuite

class ReverseLinkedListSpec extends AnyFunSuite {
  test("reverses list values") {
    assert(ReverseLinkedList.reverse(List(1, 2, 3)) == List(3, 2, 1))
    assert(ReverseLinkedList.reverse(List.empty[Int]).isEmpty)
  }
}
