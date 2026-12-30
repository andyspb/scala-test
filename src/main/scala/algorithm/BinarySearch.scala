package algorithm

object BinarySearch {
  def binarySearch(values: Seq[Int], target: Int): Int = {
    var low = 0
    var high = values.length - 1

    while (low <= high) {
      val middle = low + (high - low) / 2
      if (values(middle) == target) return middle
      if (values(middle) < target) low = middle + 1
      else high = middle - 1
    }

    -1
  }

  def main(args: Array[String]): Unit = {
    println(binarySearch(Vector(1, 3, 5, 7), 5))
  }
}
