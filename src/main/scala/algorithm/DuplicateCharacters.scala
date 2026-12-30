package algorithm

object DuplicateCharacters {
  def counts(value: String): Map[Char, Int] =
    value.groupBy(identity).map { case (character, occurrences) =>
      character -> occurrences.length
    }.filter { case (_, count) => count > 1 }

  def main(args: Array[String]): Unit = {
    println(counts("banana"))
  }
}
