package algorithm

object ReverseLinkedList {
  def reverse[A](values: List[A]): List[A] = values.reverse


  def main(args: Array[String]): Unit = {
    println(reverse(List(1, 2, 3)))
  }
}
