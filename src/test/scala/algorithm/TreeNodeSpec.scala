package algorithm

import org.scalatest.funsuite.AnyFunSuite

class TreeNodeSpec extends AnyFunSuite {
  test("supports defaults and structural equality") {
    assert(TreeNode(1) == TreeNode(1, None, None))
    assert(TreeNode(1, Some(TreeNode(2))).left.contains(TreeNode(2)))
  }
}
