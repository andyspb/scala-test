package algorithm

final case class TreeNode[A](
    value: A,
    left: Option[TreeNode[A]] = None,
    right: Option[TreeNode[A]] = None
)

object TreeNode {
  def main(args: Array[String]): Unit = {
    println(TreeNode(1, Some(TreeNode(2)), Some(TreeNode(3))))
  }
}
