package algorithm

object StandardLibrarySort {
  def sort[A](values: Seq[A])(implicit ordering: Ordering[A]): Vector[A] = values.sorted.toVector


  def main(args: Array[String]): Unit = {
    println(sort(Seq(5, 1, 4, 2)))
  }
}
