package algorithm

import org.scalatest.funsuite.AnyFunSuite

class WordCountSpec extends AnyFunSuite {
  test("counts whitespace-separated words") {
    assert(WordCount.count("  one\t two\nthree ") == 3)
    assert(WordCount.count(" \n\t ") == 0)
  }
}
