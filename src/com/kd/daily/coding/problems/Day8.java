package com.kd.daily.coding.problems;

import com.kd.utils.TreeNode;

import java.util.ArrayList;

/**
 * A unival tree (which stands for "universal value") is a tree where all nodes under it have the same value.
 *
 * Given the root to a binary tree, count the number of unival subtrees.
 *
 * For example, the following tree has 5 unival subtrees:
 *         0
 *       /   \
 *      1     0
 *          /   \
 *         1     0
 *       /  \
 *      1    1
 *
 * #google #easy
 */
public class Day8 {

  private static int UNIVAL_COUNT = 0;
  public static void main(String[] args) {

    TreeNode<Integer> root = new TreeNode<>(0);
    root.left = new TreeNode<>(1);
    root.right = new TreeNode<>(0);
    root.right.left = new TreeNode<>(1);
    root.right.right = new TreeNode<>(0);
    root.right.left.left = new TreeNode<>(1);
    root.right.left.right = new TreeNode<>(1);


    UNIVAL_COUNT = 0;
    isUnivalAndCount(root);
    System.out.println(UNIVAL_COUNT);
  }

  private static boolean isUnivalAndCount(TreeNode<Integer> root) {
    if (root == null) {
      return true;
    }

    boolean isLeftUnival = isUnivalAndCount(root.left);
    boolean isRightUnival = isUnivalAndCount(root.right);

    boolean isUnival = false;
    if (isLeftUnival && isRightUnival) {
      if ((root.left == null || root.val == root.left.val) && (root.right == null || root.val == root.right.val)) {
        UNIVAL_COUNT++;
        isUnival = true;
      }
    }

    return isUnival;
  }
}
