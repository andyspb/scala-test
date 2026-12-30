package algorithm

object MaxDigitSum {
  def maxDigitSumPair(values: Seq[Int]): Option[Long] = {
    def digitSum(value: Int): Int = math.abs(value.toLong).toString.map(_.asDigit).sum

    values
      .groupBy(digitSum)
      .values
      .filter(_.size > 1)
      .map(_.sorted.takeRight(2).map(_.toLong).sum)
      .reduceOption(_ max _)
  }


  def main(args: Array[String]): Unit = {
    println(maxDigitSumPair(Seq(51, 42, 33)))
  }
}
