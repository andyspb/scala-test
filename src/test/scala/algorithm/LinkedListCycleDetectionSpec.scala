package algorithm

import org.scalatest.funsuite.AnyFunSuite

class LinkedListCycleDetectionSpec extends AnyFunSuite {
  test("detects cyclic and acyclic lists") {
    final class Node(val value: Int, var next: Option[Node] = None)
    val tail = new Node(3)
    val middle = new Node(2, Some(tail))
    val head = new Node(1, Some(middle))
    val cycle = new Node(4)
    cycle.next = Some(cycle)

    assert(!LinkedListCycleDetection.hasCycle[Node](_.next, Some(head)))
    assert(LinkedListCycleDetection.hasCycle[Node](_.next, Some(cycle)))
    assert(!LinkedListCycleDetection.hasCycle[Node](_.next, None))
  }
}
