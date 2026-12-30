package algorithm

import org.scalatest.funsuite.AnyFunSuite

class MaxDigitSumSpec extends AnyFunSuite {
  test("finds the largest pair with matching digit sums") {
    assert(MaxDigitSum.maxDigitSumPair(Seq(51, 42, 33)) == Some(93L))
    assert(MaxDigitSum.maxDigitSumPair(Seq(1, 2, 3)).isEmpty)
  }
}
