package algorithm

object MergeSort {
  def mergeSort[A](values: Seq[A])(implicit ordering: Ordering[A]): Vector[A] = {
    if (values.length < 2) values.toVector
    else {
      val (left, right) = values.splitAt(values.length / 2)
      merge(mergeSort(left), mergeSort(right))
    }
  }

  private def merge[A](left: Vector[A], right: Vector[A])(
      implicit ordering: Ordering[A]
  ): Vector[A] = {
    val output = Vector.newBuilder[A]
    var leftIndex = 0
    var rightIndex = 0

    while (leftIndex < left.length && rightIndex < right.length) {
      if (ordering.lteq(left(leftIndex), right(rightIndex))) {
        output += left(leftIndex)
        leftIndex += 1
      } else {
        output += right(rightIndex)
        rightIndex += 1
      }
    }

    output ++= left.drop(leftIndex)
    output ++= right.drop(rightIndex)
    output.result()
  }


  def main(args: Array[String]): Unit = {
    println(mergeSort(Seq(5, 1, 4, 2)))
  }
}
