package algorithm

import scala.collection.mutable

object DijkstraShortestPaths {
  def shortestDistances(graph: Graph, source: Int): Map[Int, Long] = {
    val distances = mutable.Map(source -> 0L)
    val queue = mutable.PriorityQueue.empty[(Long, Int)](Ordering.by[(Long, Int), Long](-_._1))
    queue.enqueue((0L, source))

    while (queue.nonEmpty) {
      val (distance, node) = queue.dequeue()
      if (distance == distances(node)) {
        graph.adjacency.getOrElse(node, Vector.empty).foreach { case (neighbor, weight) =>
          require(weight >= 0, "Dijkstra requires non-negative edge weights")
          val candidateDistance = distance + weight

          if (candidateDistance < distances.getOrElse(neighbor, Long.MaxValue)) {
            distances(neighbor) = candidateDistance
            queue.enqueue((candidateDistance, neighbor))
          }
        }
      }
    }

    distances.toMap
  }

  def main(args: Array[String]): Unit = {
    val graph = Graph(Map(1 -> Vector(2 -> 4), 2 -> Vector.empty))
    println(shortestDistances(graph, 1))
  }
}
