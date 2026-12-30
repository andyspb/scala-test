package algorithm

object SubstringsOfString {
  def substrings(value: String): Vector[String] =
    (for {
      start <- value.indices
      end <- (start + 1) to value.length
    } yield value.substring(start, end)).toVector


  def main(args: Array[String]): Unit = {
    println(substrings("abc"))
  }
}
