package com.kd.daily.coding.problems;

/**
 * Implement locking in a binary tree. A binary tree node can be locked or unlocked only if all of its descendants or ancestors are not locked.
 *
 * Design a binary tree node class with the following methods:
 *
 * is_locked, which returns whether the node is locked
 * lock, which attempts to lock the node. If it cannot be locked, then it should return false. Otherwise, it should lock it and return true.
 * unlock, which unlocks the node. If it cannot be unlocked, then it should return false. Otherwise, it should unlock it and return true.
 *
 * You may augment the node to add parent pointers or any other property you would like.
 * You may assume the class is used in a single-threaded program, so there is no need for actual locks or mutexes.
 * Each method should run in O(h), where h is the height of the tree.
 *
 * #google #medium
 */
public class Day24 {

  public static class Node {
    int val;
    Node parent;
    Node left;
    Node right;
    boolean isLocked;
    boolean allDescUnlocked;

    Node() {
      allDescUnlocked = true;
    }

    Node(int val) {
      this.val = val;
      allDescUnlocked = true;
    }
  }

  public static void main(String[] args) {
    Node root = new Node(1);
    Node left = new Node(2);
    Node right = new Node(3);
    root.left = left;
    root.right = right;
    left.parent = root;
    right.parent = root;

    System.out.println(isLocked(root));
    System.out.println(isLocked(left));
    System.out.println(isLocked(right));
    System.out.println(lock(root));
    System.out.println(isLocked(root));
    System.out.println(lock(left));
    System.out.println(isLocked(left));
  }

  private static boolean isLocked(Node node) {
    return node.isLocked;
  }

  private static boolean lock(Node node) {
    if (node == null) {
      return false;
    }
    if (node.isLocked) {
      return false;
    }
    if (checkAncestorsAndDescendentsForLocked(node)) {
      return false;
    }
    Node ptr;

    node.isLocked = true;
    ptr = node.parent;
    while (ptr != null) {
      ptr.allDescUnlocked = false;
      ptr = ptr.parent;
    }
    return true;
  }

  private static boolean unlock(Node node) {
    if (node == null) {
      return false;
    }
    if (!node.isLocked) {
      return false;
    }
    if (checkAncestorsAndDescendentsForLocked(node)) {
      return false;
    }
    Node ptr;

    node.isLocked = false;

    ptr = node.parent;
    while (ptr != null) {
      if (ptr.left == null || (ptr.left.allDescUnlocked && !ptr.left.isLocked)) {
        if (ptr.right == null || ptr.right.allDescUnlocked && !ptr.right.isLocked) {
          ptr.allDescUnlocked = true;
        }
      }
      ptr = ptr.parent;
    }
    return true;
  }

  private static boolean checkAncestorsAndDescendentsForLocked(Node node) {
    if (!node.allDescUnlocked) {
      return true;
    }
    Node ptr = node.parent;
    while (ptr != null) {
      if (ptr.isLocked) {
        return true;
      }
      ptr = ptr.parent;
    }
    return false;
  }
}
