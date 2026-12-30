package algorithm

final case class Graph(adjacency: Map[Int, Vector[(Int, Int)]])

object Graph {
  def main(args: Array[String]): Unit = {
    println(Graph(Map(1 -> Vector(2 -> 3), 2 -> Vector.empty)))
  }
}
