package algorithm

object SortLinkedList {
  def sort[A](values: List[A])(implicit ordering: Ordering[A]): List[A] = values.sorted


  def main(args: Array[String]): Unit = {
    println(sort(List(3, 1, 2)))
  }
}
