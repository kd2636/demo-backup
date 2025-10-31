package com.kd.daily.coding.problems;

import com.kd.utils.TreeNode;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Given the root to a binary tree, implement serialize(root), which serializes the tree into a string, and deserialize(s), which deserializes the string back into the tree.
 *
 * For example, given the following Node class
 *
 * class Node:
 *     def __init__(self, val, left=None, right=None):
 *         self.val = val
 *         self.left = left
 *         self.right = right
 * The following test should pass:
 *
 * node = Node('root', Node('left', Node('left.left')), Node('right'))
 * assert deserialize(serialize(node)).left.left.val == 'left.left'
 *
 * #google
 * https://leetcode.com/problems/serialize-and-deserialize-binary-tree/description/
 */
public class Day3 {

  public static final String NULL_NODE_VAL = "*";
  public static final String DELIMITER = ",";

  public static void main(String[] args) {
    /*
                  root
                  /   \
                left  right
                /
            left.left
     */
    TreeNode<String> root = new TreeNode<>("root", new TreeNode<>("left", new TreeNode<>("left.left"), null), new TreeNode<>("right"));

    Day3 day3 = new Day3();
    String serializedTree = day3.serialize(root);
    System.out.println("Serialized string : " + serializedTree);

    TreeNode<String> resRoot = day3.deserialize(serializedTree);
    System.out.println(resRoot.left.left.val.equals("left.left"));
    System.out.println(resRoot.val);
    System.out.println(resRoot.left.val);
    System.out.println(resRoot.right.val);
    System.out.println(resRoot.left.left.val);
    System.out.println(resRoot.left.right == null);
    System.out.println(resRoot.right.left == null);
    System.out.println(resRoot.right.right == null);
    System.out.println(resRoot.left.left.left == null);
    System.out.println(resRoot.left.left.right == null);
  }

  private String serialize(TreeNode<String> root) {
    if (root == null) {
      return NULL_NODE_VAL;
    }
    return serializeHeler(root);
  }

  private String serializeHeler(TreeNode<String> root) {
    if (root == null) {
      return NULL_NODE_VAL;
    }

    return root.val + DELIMITER + serializeHeler(root.left) + DELIMITER + serializeHeler(root.right);
  }

  private TreeNode<String> deserialize(String serializedTree) {
    if (serializedTree == null || serializedTree.isEmpty()) return null;

    Queue<String> nodes = new LinkedList<>(Arrays.asList(serializedTree.split(DELIMITER)));
    return deserializeHelper(nodes);

  }

  private TreeNode<String> deserializeHelper(Queue<String> nodes) {
    if (nodes.isEmpty()) {
      return null;
    }
    String node = nodes.poll();
    if (node.equals(NULL_NODE_VAL)) {
      return null;
    } else {
      TreeNode<String> root = new TreeNode<>(node);
      root.left = deserializeHelper(nodes);
      root.right = deserializeHelper(nodes);
      return root;
    }
  }
}
