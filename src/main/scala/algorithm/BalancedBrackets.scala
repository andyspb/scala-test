package algorithm

object BalancedBrackets {
  private val openingBrackets = Set('(', '[', '{')
  private val matchingOpeningBracket = Map(')' -> '(', ']' -> '[', '}' -> '{')

  def isBalanced(value: String): Boolean = {
    val stack = scala.collection.mutable.ArrayBuffer.empty[Char]

    value.foreach { character =>
      if (openingBrackets(character)) stack += character
      else matchingOpeningBracket.get(character).foreach { expectedOpeningBracket =>
        if (stack.isEmpty || stack.remove(stack.length - 1) != expectedOpeningBracket) {
          return false
        }
      }
    }

    stack.isEmpty
  }

  def main(args: Array[String]): Unit = {
    println(isBalanced("{[()]}"))
  }
}
