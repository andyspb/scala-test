package algorithm

object LinkedListCycleDetection {
  def hasCycle[A](next: A => Option[A], head: Option[A]): Boolean = {
    var slow = head
    var fast = head

    while (fast.flatMap(next).nonEmpty) {
      slow = slow.flatMap(next)
      fast = fast.flatMap(next).flatMap(next)
      if (slow == fast) return true
    }

    false
  }

  def main(args: Array[String]): Unit = {
    final case class Node(value: Int, next: Option[Node] = None)
    println(hasCycle[Node](_.next, Some(Node(1))))
  }
}
