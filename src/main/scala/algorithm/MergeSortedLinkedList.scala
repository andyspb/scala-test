package algorithm

object MergeSortedLinkedList {
  def mergeSortedLists[A](left: List[A], right: List[A])(
      implicit ordering: Ordering[A]
  ): List[A] = {
    @annotation.tailrec
    def merge(remainingLeft: List[A], remainingRight: List[A], result: List[A]): List[A] =
      (remainingLeft, remainingRight) match {
        case (Nil, _) => result.reverse ::: remainingRight
        case (_, Nil) => result.reverse ::: remainingLeft
        case (leftHead :: leftTail, rightHead :: rightTail) if ordering.lteq(leftHead, rightHead) =>
          merge(leftTail, remainingRight, leftHead :: result)
        case (leftHead :: leftTail, rightHead :: rightTail) =>
          merge(remainingLeft, rightTail, rightHead :: result)
      }

    merge(left, right, Nil)
  }


  def main(args: Array[String]): Unit = {
    println(mergeSortedLists(List(1, 4), List(2, 3)))
  }
}
