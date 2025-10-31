package com.kd.utils;

public class TreeNode<E> {

  public E val;
  public TreeNode<E> left;
  public TreeNode<E> right;

  public TreeNode() {
  }

  public TreeNode(E val) {
    this.val = val;
    this.left = null;
    this.right = null;
  }

  public TreeNode(E val, TreeNode<E> left, TreeNode<E> right) {
    this.val = val;
    this.left = left;
    this.right = right;
  }
}
