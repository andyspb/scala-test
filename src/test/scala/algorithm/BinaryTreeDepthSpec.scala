package algorithm

import org.scalatest.funsuite.AnyFunSuite

class BinaryTreeDepthSpec extends AnyFunSuite {
  test("returns zero for an empty tree") {
    val tree = Some(TreeNode(2, Some(TreeNode(1)), Some(TreeNode(3))))

    assert(BinaryTreeDepth.depth(None) == 0)
    assert(BinaryTreeDepth.depth(tree) == 2)
  }
}
