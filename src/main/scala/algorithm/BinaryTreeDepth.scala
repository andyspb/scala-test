package algorithm

object BinaryTreeDepth {
  def depth[A](root: Option[TreeNode[A]]): Int =
    root.map(node => 1 + math.max(depth(node.left), depth(node.right))).getOrElse(0)


  def main(args: Array[String]): Unit = {
    val tree = Some(TreeNode(2, Some(TreeNode(1)), Some(TreeNode(3))))
    println(depth(tree))
  }
}
