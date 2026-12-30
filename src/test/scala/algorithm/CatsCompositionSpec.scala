package algorithm

import cats.data.NonEmptyList
import org.scalatest.funsuite.AnyFunSuite

class CatsCompositionSpec extends AnyFunSuite {
  test("AlgorithmValidation validates integers, removal counts, and parsing") {
    assert(AlgorithmValidation.nonNegativeIntegers(Seq(0, 3)).toEither == Right(Vector(0, 3)))
    assert(
      AlgorithmValidation.nonNegativeIntegers(Seq(-1, -2)).toEither.swap.toOption.get.toList ==
        List("value at index 0 must be non-negative", "value at index 1 must be non-negative")
    )
    assert(AlgorithmValidation.removalCount("abc", 2).toEither == Right(2))
    assert(AlgorithmValidation.removalCount("abc", 4).isInvalid)
    assert(AlgorithmValidation.parseIntegers(Seq("12", "3")) == Right(Vector(12, 3)))
    assert(
      AlgorithmValidation.parseIntegers(Seq("oops")) ==
        Left(NonEmptyList.one("'oops' is not a valid 32-bit integer"))
    )
  }

  test("LexicographicallySmallestString removes the requested characters") {
    assert(LexicographicallySmallestString.validated("cbacd", 2).toEither == Right("acd"))
    assert(LexicographicallySmallestString.either("abc", 4).isLeft)
    assert(LexicographicallySmallestString.lexicographicallySmallestAfterRemoving("cbacd", 2) == "acd")
    intercept[IllegalArgumentException] {
      LexicographicallySmallestString.lexicographicallySmallestAfterRemoving("abc", 4)
    }
  }

  test("RadixSort validates and sorts integer and text input") {
    assert(RadixSort.radixSort(Seq(91, 3, 10, 3, 0)) == Vector(0, 3, 3, 10, 91))
    assert(RadixSort.radixSort(Seq.empty[Int]).isEmpty)
    assert(RadixSort.radixSortValidated(Seq(-1)).isInvalid)
    assert(RadixSort.radixSortEither(Seq(4, -1)).isLeft)
    assert(RadixSort.radixSortText(Seq("12", "3", "0")) == Right(Vector(0, 3, 12)))
    assert(RadixSort.radixSortText(Seq("oops", "3")).isLeft)
    intercept[IllegalArgumentException] {
      RadixSort.radixSort(Seq(-1))
    }
  }
}
