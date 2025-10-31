package com.kd.utils;

public class XORNode {
  public int val;
  public int both; // XOR of prev and next node address

  public XORNode(int val) {
    this.val = val;
  }

  public XORNode(int val, int both) {
    this.val = val;
    this.both = both;
  }
}
