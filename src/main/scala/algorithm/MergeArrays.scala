package algorithm

object MergeArrays {
  def mergeSorted[A](left: Seq[A], right: Seq[A])(implicit ordering: Ordering[A]): Vector[A] = {
    val merged = Vector.newBuilder[A]
    var leftIndex = 0
    var rightIndex = 0

    while (leftIndex < left.length && rightIndex < right.length) {
      if (ordering.lteq(left(leftIndex), right(rightIndex))) {
        merged += left(leftIndex)
        leftIndex += 1
      } else {
        merged += right(rightIndex)
        rightIndex += 1
      }
    }

    merged ++= left.drop(leftIndex)
    merged ++= right.drop(rightIndex)
    merged.result()
  }


  def main(args: Array[String]): Unit = {
    println(mergeSorted(Seq(1, 4), Seq(2, 3)))
  }
}
