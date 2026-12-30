package algorithm

import org.scalatest.funsuite.AnyFunSuite

class BinaryTreeInsertionSpec extends AnyFunSuite {
  test("preserves binary search tree order") {
    val values = List(4, 2, 6, 1, 3)
    val inserted = values.foldLeft(Option.empty[TreeNode[Int]]) {
      case (root, value) => Some(BinaryTreeInsertion.insertIntoBst(root, value))
    }
    val expected = Some(
      TreeNode(4, Some(TreeNode(2, Some(TreeNode(1)), Some(TreeNode(3)))), Some(TreeNode(6)))
    )

    assert(inserted == expected)
  }
}
