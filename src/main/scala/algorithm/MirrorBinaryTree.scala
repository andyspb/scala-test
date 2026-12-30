package algorithm

object MirrorBinaryTree {
  def mirror[A](root: Option[TreeNode[A]]): Option[TreeNode[A]] = root.map { node =>
    TreeNode(node.value, mirror(node.right), mirror(node.left))
  }

  def main(args: Array[String]): Unit = {
    println(mirror(Some(TreeNode(1, Some(TreeNode(2))))))
  }
}
