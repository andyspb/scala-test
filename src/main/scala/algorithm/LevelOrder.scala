package algorithm

import scala.collection.mutable

object LevelOrder {
  def levelOrder[A](root: Option[TreeNode[A]]): Vector[A] = {
    val queue = mutable.Queue.empty[TreeNode[A]]
    val values = Vector.newBuilder[A]
    root.foreach(queue.enqueue(_))

    while (queue.nonEmpty) {
      val node = queue.dequeue()
      values += node.value
      node.left.foreach(queue.enqueue(_))
      node.right.foreach(queue.enqueue(_))
    }

    values.result()
  }


  def main(args: Array[String]): Unit = {
    println(levelOrder(Some(TreeNode(2, Some(TreeNode(1)), Some(TreeNode(3))))))
  }
}
