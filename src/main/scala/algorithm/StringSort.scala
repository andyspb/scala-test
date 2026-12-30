package algorithm

object StringSort {
  def sort(value: String): String = value.sorted


  def main(args: Array[String]): Unit = {
    println(sort("dcba"))
  }
}
