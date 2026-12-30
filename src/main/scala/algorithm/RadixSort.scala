package algorithm

import cats.data.{NonEmptyList, ValidatedNel}
import cats.syntax.all._

object RadixSort {
  def radixSortValidated(values: Seq[Int]): ValidatedNel[String, Vector[Int]] =
    AlgorithmValidation.nonNegativeIntegers(values).map(sortNonNegative)

  def radixSort(values: Seq[Int]): Vector[Int] =
    radixSortEither(values).fold(
      errors => throw new IllegalArgumentException(errors.toList.mkString("; ")),
      identity
    )

  def radixSortEither(values: Seq[Int]): Either[NonEmptyList[String], Vector[Int]] =
    radixSortValidated(values).toEither

  /** Parses decimal strings and sorts them, stopping at the first invalid value. */
  def radixSortText(values: Seq[String]): Either[NonEmptyList[String], Vector[Int]] =
    AlgorithmValidation.parseIntegers(values).flatMap(radixSortEither)

  private def sortNonNegative(values: Seq[Int]): Vector[Int] = {
    var sortedValues = values.toArray

    if (sortedValues.nonEmpty) {
      var exponent = 1L

      while (
        exponent <= Int.MaxValue && sortedValues.exists(value => value.toLong / exponent > 0)
      ) {
        val counts = Array.fill(10)(0)
        sortedValues.foreach { value =>
          val digit = ((value.toLong / exponent) % 10).toInt
          counts(digit) += 1
        }

        var digit = 1
        while (digit < counts.length) {
          counts(digit) += counts(digit - 1)
          digit += 1
        }

        val output = new Array[Int](sortedValues.length)
        var index = sortedValues.length - 1
        while (index >= 0) {
          val currentDigit = ((sortedValues(index).toLong / exponent) % 10).toInt
          counts(currentDigit) -= 1
          output(counts(currentDigit)) = sortedValues(index)
          index -= 1
        }

        sortedValues = output
        exponent *= 10
      }
    }

    sortedValues.toVector
  }


  def main(args: Array[String]): Unit = {
    println(radixSort(Seq(91, 3, 10, 3, 0)))
  }
}
