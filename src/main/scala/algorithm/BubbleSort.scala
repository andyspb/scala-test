package algorithm

object BubbleSort {
  def bubbleSort[A](values: Seq[A])(implicit ordering: Ordering[A]): Vector[A] = {
    val sortedValues = values.toArray[Any].asInstanceOf[Array[A]]
    var lastUnsortedIndex = sortedValues.length - 1
    var swapped = true

    while (lastUnsortedIndex > 0 && swapped) {
      swapped = false
      var index = 0

      while (index < lastUnsortedIndex) {
        if (ordering.gt(sortedValues(index), sortedValues(index + 1))) {
          val currentValue = sortedValues(index)
          sortedValues(index) = sortedValues(index + 1)
          sortedValues(index + 1) = currentValue
          swapped = true
        }
        index += 1
      }

      lastUnsortedIndex -= 1
    }

    sortedValues.toVector
  }

  def main(args: Array[String]): Unit = {
    println(bubbleSort(Seq(5, 1, 4, 2)))
  }
}
