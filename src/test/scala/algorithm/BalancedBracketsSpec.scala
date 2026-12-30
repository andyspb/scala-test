package algorithm

import org.scalatest.funsuite.AnyFunSuite

class BalancedBracketsSpec extends AnyFunSuite {
  test("accepts balanced pairs and rejects mismatches") {
    assert(BalancedBrackets.isBalanced("{[()]}"))
    assert(BalancedBrackets.isBalanced("text (with [brackets])"))
    assert(!BalancedBrackets.isBalanced("{[(])}"))
    assert(!BalancedBrackets.isBalanced("(()"))
  }
}
