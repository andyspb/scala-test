package algorithm

import org.scalatest.funsuite.AnyFunSuite

class BinaryTreeClosestLeafSpec extends AnyFunSuite {
  private val tree = Some(
    TreeNode(
      4,
      Some(TreeNode(2, Some(TreeNode(1)), Some(TreeNode(3)))),
      Some(TreeNode(6))
    )
  )

  test("finds the nearest leaf for a target") {
    assert(BinaryTreeClosestLeaf.closestLeafDistance(tree, 2).contains(1))
    assert(BinaryTreeClosestLeaf.closestLeafDistance(tree, 4).contains(1))
    assert(BinaryTreeClosestLeaf.closestLeafDistance(tree, 99).isEmpty)
    assert(BinaryTreeClosestLeaf.closestLeafDistance(None, 4).isEmpty)
  }
}
