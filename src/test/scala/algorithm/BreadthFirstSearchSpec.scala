package algorithm

import org.scalatest.funsuite.AnyFunSuite

class BreadthFirstSearchSpec extends AnyFunSuite {
  test("traverses each reachable node once") {
    val graph = Graph(Map(1 -> Vector(2 -> 1, 3 -> 1), 2 -> Vector(1 -> 1), 3 -> Vector.empty))

    assert(BreadthFirstSearch.traverse(graph, 1) == Vector(1, 2, 3))
    assert(BreadthFirstSearch.traverse(graph, 9) == Vector(9))
  }
}
