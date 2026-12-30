package algorithm

object ShellSort {
  def shellSort[A](values: Seq[A])(implicit ordering: Ordering[A]): Vector[A] = {
    val sortedValues = values.toArray[Any].asInstanceOf[Array[A]]
    var gap = sortedValues.length / 2

    while (gap > 0) {
      var index = gap

      while (index < sortedValues.length) {
        val value = sortedValues(index)
        var insertionIndex = index

        while (insertionIndex >= gap && ordering.gt(sortedValues(insertionIndex - gap), value)) {
          sortedValues(insertionIndex) = sortedValues(insertionIndex - gap)
          insertionIndex -= gap
        }

        sortedValues(insertionIndex) = value
        index += 1
      }

      gap /= 2
    }

    sortedValues.toVector
  }


  def main(args: Array[String]): Unit = {
    println(shellSort(Seq(5, 1, 4, 2)))
  }
}
