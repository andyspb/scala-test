package algorithm

object InsertionSort {
  def insertionSort[A](values: Seq[A])(implicit ordering: Ordering[A]): Vector[A] = {
    val sortedValues = values.toArray[Any].asInstanceOf[Array[A]]
    var index = 1

    while (index < sortedValues.length) {
      val value = sortedValues(index)
      var insertionIndex = index - 1

      while (insertionIndex >= 0 && ordering.gt(sortedValues(insertionIndex), value)) {
        sortedValues(insertionIndex + 1) = sortedValues(insertionIndex)
        insertionIndex -= 1
      }

      sortedValues(insertionIndex + 1) = value
      index += 1
    }

    sortedValues.toVector
  }


  def main(args: Array[String]): Unit = {
    println(insertionSort(Seq(5, 1, 4, 2)))
  }
}
