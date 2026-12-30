package algorithm

object FirstNonRepeatedCharacter {
  def find(value: String): Option[Char] = {
    val counts = value.groupBy(identity).map { case (character, occurrences) =>
      character -> occurrences.length
    }

    value.find(character => counts(character) == 1)
  }

  def main(args: Array[String]): Unit = {
    println(find("swiss"))
  }
}
