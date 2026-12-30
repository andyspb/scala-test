package algorithm

import org.scalatest.funsuite.AnyFunSuite

class MirrorBinaryTreeSpec extends AnyFunSuite {
  test("swaps the left and right branches") {
    val tree = Some(TreeNode(4, Some(TreeNode(2)), Some(TreeNode(6))))
    val mirrored = MirrorBinaryTree.mirror(tree)

    assert(mirrored == Some(TreeNode(4, Some(TreeNode(6)), Some(TreeNode(2)))))
    assert(MirrorBinaryTree.mirror(None).isEmpty)
  }
}
