package algorithm

import org.scalatest.funsuite.AnyFunSuite

class LevelOrderSpec extends AnyFunSuite {
  test("returns tree values breadth first") {
    val tree = Some(TreeNode(4, Some(TreeNode(2)), Some(TreeNode(6))))

    assert(LevelOrder.levelOrder(tree) == Vector(4, 2, 6))
    assert(LevelOrder.levelOrder(None).isEmpty)
  }
}
