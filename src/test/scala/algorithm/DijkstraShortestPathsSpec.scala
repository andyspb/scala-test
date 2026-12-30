package algorithm

import org.scalatest.funsuite.AnyFunSuite

class DijkstraShortestPathsSpec extends AnyFunSuite {
  test("returns shortest reachable distances and rejects negative edges") {
    val graph = Graph(Map(1 -> Vector(2 -> 2, 3 -> 5), 2 -> Vector(3 -> 1), 3 -> Vector.empty))

    assert(DijkstraShortestPaths.shortestDistances(graph, 1) == Map(1 -> 0L, 2 -> 2L, 3 -> 3L))
    intercept[IllegalArgumentException] {
      DijkstraShortestPaths.shortestDistances(Graph(Map(1 -> Vector(2 -> -1))), 1)
    }
  }
}
