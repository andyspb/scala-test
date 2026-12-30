package algorithm

object Fibonacci {
  def nth(index: Int): BigInt = {
    require(index >= 0, "index must be non-negative")

    var previous = BigInt(0)
    var current = BigInt(1)
    var position = 0

    while (position < index) {
      val next = previous + current
      previous = current
      current = next
      position += 1
    }

    previous
  }


  def main(args: Array[String]): Unit = {
    println(nth(10))
  }
}
