package algorithm

import org.scalatest.funsuite.AnyFunSuite

class ToeplitzMatrixSpec extends AnyFunSuite {
  test("checks diagonal equality") {
    assert(ToeplitzMatrix.isToeplitz(Seq(Seq(1, 2, 3), Seq(4, 1, 2), Seq(5, 4, 1))))
    assert(!ToeplitzMatrix.isToeplitz(Seq(Seq(1, 2), Seq(3, 9))))
  }
}
