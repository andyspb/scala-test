package algorithm

object HeapSort {
  def heapSort(values: Seq[Int]): Vector[Int] = {
    val sortedValues = values.toArray

    def siftDown(rootIndex: Int, heapSize: Int): Unit = {
      var root = rootIndex
      var finished = false

      while (!finished && root * 2 + 1 < heapSize) {
        var largerChild = root * 2 + 1
        val hasRightChild = largerChild + 1 < heapSize
        if (hasRightChild && sortedValues(largerChild) < sortedValues(largerChild + 1)) {
          largerChild += 1
        }

        if (sortedValues(root) < sortedValues(largerChild)) {
          val value = sortedValues(root)
          sortedValues(root) = sortedValues(largerChild)
          sortedValues(largerChild) = value
          root = largerChild
        } else {
          finished = true
        }
      }
    }

    var index = sortedValues.length / 2 - 1
    while (index >= 0) {
      siftDown(index, sortedValues.length)
      index -= 1
    }

    index = sortedValues.length - 1
    while (index > 0) {
      val maximum = sortedValues(0)
      sortedValues(0) = sortedValues(index)
      sortedValues(index) = maximum
      siftDown(0, index)
      index -= 1
    }

    sortedValues.toVector
  }


  def main(args: Array[String]): Unit = {
    println(heapSort(Seq(5, 1, 4, 2)))
  }
}
