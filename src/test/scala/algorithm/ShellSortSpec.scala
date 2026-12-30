package algorithm

import org.scalatest.funsuite.AnyFunSuite

class ShellSortSpec extends AnyFunSuite {
  test("orders values and handles empty input") {
    assert(ShellSort.shellSort(Seq(5, 1, 4, 2, 8, 2)) == Vector(1, 2, 2, 4, 5, 8))
    assert(ShellSort.shellSort(Seq.empty[Int]).isEmpty)
  }
}
