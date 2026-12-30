package algorithm

object SelectionSort {
  def selectionSort[A](values: Seq[A])(implicit ordering: Ordering[A]): Vector[A] = {
    val sortedValues = values.toArray[Any].asInstanceOf[Array[A]]
    var index = 0

    while (index < sortedValues.length) {
      var smallestIndex = index
      var candidateIndex = index + 1

      while (candidateIndex < sortedValues.length) {
        if (ordering.lt(sortedValues(candidateIndex), sortedValues(smallestIndex))) {
          smallestIndex = candidateIndex
        }
        candidateIndex += 1
      }

      val value = sortedValues(index)
      sortedValues(index) = sortedValues(smallestIndex)
      sortedValues(smallestIndex) = value
      index += 1
    }

    sortedValues.toVector
  }


  def main(args: Array[String]): Unit = {
    println(selectionSort(Seq(5, 1, 4, 2)))
  }
}
