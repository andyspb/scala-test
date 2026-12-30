package algorithm

import org.scalatest.funsuite.AnyFunSuite

class FibonacciSpec extends AnyFunSuite {
  test("returns the nth value and rejects negative indices") {
    assert(Fibonacci.nth(0) == 0)
    assert(Fibonacci.nth(1) == 1)
    assert(Fibonacci.nth(10) == 55)
    intercept[IllegalArgumentException](Fibonacci.nth(-1))
  }
}
