package com.kd.daily.coding.problems;

import com.kd.utils.XORNode;

import java.util.HashMap;
import java.util.Map;

/**
 * An XOR linked list is a more memory efficient doubly linked list.
 * Instead of each node holding next and prev fields, it holds a field named both, which is an XOR of the next node and the previous node.
 * Implement an XOR linked list; it has an add(element) which adds the element to the end, and a get(index) which returns the node at index.
 *
 * If using a language that has no pointers (such as Python), you can assume you have access to
 * get_pointer and dereference_pointer functions that converts between nodes and memory addresses.
 *
 * #google
 */
public class Day6 {

  private XORNode head;
  private XORNode tail;
  Map<Integer, XORNode> map = new HashMap<>(); // required for returning node from address

  public static void main(String[] args) {
    Day6 day6 = new Day6();

    day6.addElement(10);
    day6.addElement(20);
    day6.addElement(30);
    day6.addElement(40);

    System.out.println(day6.getNode(0).val);
    System.out.println(day6.getNode(1).val);
    System.out.println(day6.getNode(2).val);
    System.out.println(day6.getNode(3).val);
    System.out.println(day6.getNode(4) == null);
    System.out.println(day6.getNode(5) == null);
    System.out.println(day6.getNode(-1) == null);
  }


  // XOR Property 1 : A ^ 0 = A

  // XOR Property 2 : (A ^ B) ^ C = A ^ (B ^ C)
  // --> (A ^ B) ^ A = (A ^ A) ^ B
  // --> (A ^ B) ^ A = 0 ^ B
  // --> (A ^ B) ^ A = B

  /**
   * Adds element at the end.
   *
   */
  public void addElement(int val) {
    XORNode newNode = new XORNode(val);
    newNode.both = getNodeAddress(tail); // A ^ 0 = A
    if (head == null) {
      head = newNode;
      tail = newNode;
    } else {
      tail.both = tail.both ^ getNodeAddress(newNode); // updating prev tail
      tail = newNode;
    }

    map.put(getNodeAddress(newNode), newNode);
  }

  /**
   * Returns node at the given index.
   *
   */
  public XORNode getNode(int index) {
    if (head == null || index < 0) {
      return null;
    }

    XORNode ptr = head;
    XORNode prev = null;
    for (int i = 0; i < index; i++) {
      int nextAddress = ptr.both ^ getNodeAddress(prev); // (A ^ B) ^ A = B
      prev = ptr;
      ptr = getNodeFromAddress(nextAddress);
      if (ptr == null) {
        break;
      }
    }
    return ptr;
  }


  /**
   * dereference_pointer method
   */
  private int getNodeAddress(XORNode node) {
    return System.identityHashCode(node);
  }

  /**
   * get_pointer method
   */
  private XORNode getNodeFromAddress(int address) {
    if (address == 0) return null;
    return map.getOrDefault(address, null);
  }


}
