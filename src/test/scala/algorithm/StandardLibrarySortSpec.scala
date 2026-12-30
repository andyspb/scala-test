package algorithm

import org.scalatest.funsuite.AnyFunSuite

class StandardLibrarySortSpec extends AnyFunSuite {
  test("orders values") {
    assert(StandardLibrarySort.sort(Seq(5, 1, 4, 2, 8, 2)) == Vector(1, 2, 2, 4, 5, 8))
    assert(StandardLibrarySort.sort(Seq.empty[Int]).isEmpty)
  }
}
