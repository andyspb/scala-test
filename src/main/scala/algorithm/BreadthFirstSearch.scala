package algorithm

import scala.collection.mutable

object BreadthFirstSearch {
  def traverse(graph: Graph, source: Int): Vector[Int] = {
    val visited = mutable.Set(source)
    val queue = mutable.Queue(source)
    val traversal = Vector.newBuilder[Int]

    while (queue.nonEmpty) {
      val node = queue.dequeue()
      traversal += node
      graph.adjacency.getOrElse(node, Vector.empty).foreach { case (neighbor, _) =>
        if (visited.add(neighbor)) queue.enqueue(neighbor)
      }
    }

    traversal.result()
  }

  def main(args: Array[String]): Unit = {
    val graph = Graph(Map(1 -> Vector(2 -> 1), 2 -> Vector.empty))
    println(traverse(graph, 1))
  }
}
