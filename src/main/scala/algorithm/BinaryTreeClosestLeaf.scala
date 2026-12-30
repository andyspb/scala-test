package algorithm

object BinaryTreeClosestLeaf {
  def closestLeafDistance[A](root: Option[TreeNode[A]], target: A): Option[Int] = {
    def nearestLeafDistance(node: Option[TreeNode[A]]): Option[Int] = node.map { current =>
      if (current.left.isEmpty && current.right.isEmpty) 0
      else {
        val childDistances =
          nearestLeafDistance(current.left).map(_ + 1).toSeq ++
            nearestLeafDistance(current.right).map(_ + 1).toSeq
        childDistances.min
      }
    }

    // Store the target distance and the best leaf distance below each node.
    def search(node: Option[TreeNode[A]]): (Option[Int], Option[Int]) = node match {
      case None => (None, None)
      case Some(current) =>
        val (leftTargetDistance, leftBestDistance) = search(current.left)
        val (rightTargetDistance, rightBestDistance) = search(current.right)
        val isTarget = current.value == target
        val targetDistance =
          if (isTarget) Some(0)
          else leftTargetDistance.map(_ + 1).orElse(rightTargetDistance.map(_ + 1))

        val candidateDistances =
          leftBestDistance.toSeq ++
            rightBestDistance.toSeq ++
            (if (isTarget) nearestLeafDistance(Some(current)).toSeq else Seq.empty) ++
            (if (!isTarget) {
               leftTargetDistance.toSeq.flatMap { distance =>
                 nearestLeafDistance(current.right).map(distance + 2 + _)
               }
             } else Seq.empty) ++
            (if (!isTarget) {
               rightTargetDistance.toSeq.flatMap { distance =>
                 nearestLeafDistance(current.left).map(distance + 2 + _)
               }
             } else Seq.empty)

        (targetDistance, candidateDistances.reduceOption(_ min _))
    }

    search(root)._2
  }


  def main(args: Array[String]): Unit = {
    println(closestLeafDistance(Some(TreeNode(2, Some(TreeNode(1)), Some(TreeNode(3)))), 2))
  }
}
