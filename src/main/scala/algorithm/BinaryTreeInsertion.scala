package algorithm

object BinaryTreeInsertion {
  def insertIntoBst(root: Option[TreeNode[Int]], value: Int): TreeNode[Int] = root match {
    case None => TreeNode(value)
    case Some(node) if value < node.value =>
      node.copy(left = Some(insertIntoBst(node.left, value)))
    case Some(node) =>
      node.copy(right = Some(insertIntoBst(node.right, value)))
  }

  def main(args: Array[String]): Unit = {
    println(insertIntoBst(None, 8))
  }
}
