package algorithm

import org.scalatest.funsuite.AnyFunSuite

class GraphSpec extends AnyFunSuite {
  test("stores weighted adjacency lists") {
    val graph = Graph(Map(1 -> Vector(2 -> 5), 2 -> Vector.empty))

    assert(graph.adjacency(1) == Vector(2 -> 5))
    assert(graph == Graph(Map(1 -> Vector(2 -> 5), 2 -> Vector.empty)))
  }
}
