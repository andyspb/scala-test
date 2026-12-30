package algorithm

import cats.data.{NonEmptyList, ValidatedNel}
import cats.syntax.all._

object LexicographicallySmallestString {
  def validated(value: String, count: Int): ValidatedNel[String, String] =
    AlgorithmValidation.removalCount(value, count).map(_ => remove(value, count))

  def either(value: String, count: Int): Either[NonEmptyList[String], String] =
    validated(value, count).toEither

  def lexicographicallySmallestAfterRemoving(value: String, count: Int): String =
    either(value, count).fold(
      errors => throw new IllegalArgumentException(errors.toList.mkString("; ")),
      identity
    )

  private def remove(value: String, count: Int): String = {
    val stack = scala.collection.mutable.ArrayBuffer.empty[Char]
    var remainingRemovals = count

    value.foreach { character =>
      while (remainingRemovals > 0 && stack.nonEmpty && stack.last > character) {
        stack.remove(stack.length - 1)
        remainingRemovals -= 1
      }
      stack += character
    }

    stack.take(stack.length - remainingRemovals).mkString
  }


  def main(args: Array[String]): Unit = {
    println(lexicographicallySmallestAfterRemoving("cbacd", 2))
  }
}
