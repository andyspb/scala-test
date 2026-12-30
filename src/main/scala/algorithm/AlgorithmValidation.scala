package algorithm

import cats.data.{NonEmptyList, ValidatedNel}
import cats.syntax.all._

import scala.util.Try

object AlgorithmValidation {
  def nonNegativeIntegers(values: Seq[Int]): ValidatedNel[String, Vector[Int]] =
    values.zipWithIndex.foldLeft(Vector.empty[Int].validNel[String]) {
      case (checked, (value, index)) =>
        val current =
          if (value >= 0) value.validNel[String]
          else s"value at index $index must be non-negative".invalidNel[Int]
        checked.product(current).map { case (acc, item) => acc :+ item }
    }

  def removalCount(value: String, count: Int): ValidatedNel[String, Int] =
    if (count >= 0 && count <= value.length) count.validNel[String]
    else s"count must be between 0 and ${value.length}".invalidNel[Int]

  def parseIntegers(values: Seq[String]): Either[NonEmptyList[String], Vector[Int]] =
    values.foldLeft(Right(Vector.empty): Either[String, Vector[Int]]) { (parsed, raw) =>
      parsed.flatMap { numbers =>
        Try(raw.toInt)
          .toEither
          .leftMap(_ => s"'$raw' is not a valid 32-bit integer")
          .map(numbers :+ _)
      }
    }.leftMap(NonEmptyList.one)


  def main(args: Array[String]): Unit = {
    println(parseIntegers(Seq("8", "13")))
  }
}
