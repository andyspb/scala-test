package algorithm

object ToeplitzMatrix {
  def isToeplitz(matrix: Seq[Seq[Int]]): Boolean =
    matrix.indices.forall { row =>
      matrix(row).indices.forall { column =>
        row == 0 || column == 0 || matrix(row)(column) == matrix(row - 1)(column - 1)
      }
    }


  def main(args: Array[String]): Unit = {
    println(isToeplitz(Seq(Seq(1, 2), Seq(3, 1))))
  }
}
