package algorithm

object Anagram {
  def isAnagram(left: String, right: String): Boolean = {
    def normalized(value: String): String =
      value.toLowerCase(java.util.Locale.ROOT).filterNot(_.isWhitespace).sorted

    normalized(left) == normalized(right)
  }

  def main(args: Array[String]): Unit = {
    println(isAnagram("Dormitory", "Dirty room"))
  }
}
