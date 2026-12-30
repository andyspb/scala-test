package algorithm

object QuickSort {
  def quickSort[A](values: Seq[A])(implicit ordering: Ordering[A]): Vector[A] = {
    def sort(items: Vector[A]): Vector[A] = {
      if (items.length < 2) items
      else {
        val pivot = items(items.length / 2)
        val smaller = items.filter(ordering.lt(_, pivot))
        val equal = items.filter(ordering.equiv(_, pivot))
        val larger = items.filter(ordering.gt(_, pivot))
        sort(smaller) ++ equal ++ sort(larger)
      }
    }

    sort(values.toVector)
  }


  def main(args: Array[String]): Unit = {
    println(quickSort(Seq(5, 1, 4, 2)))
  }
}
