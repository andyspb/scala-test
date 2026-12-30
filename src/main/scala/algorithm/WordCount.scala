package algorithm

object WordCount {
  def count(text: String): Int = text.trim.split("\\s+").count(_.nonEmpty)

  def main(args: Array[String]): Unit = {
    val str = "one two three"
    println(str)
    println(count(str))
  }
}
