package com.kd.daily.coding.problems;

import com.kd.utils.ListNode;

/**
 * Given a singly linked list and an integer k, remove the kth last element from the list.
 * k is guaranteed to be smaller than the length of the list.
 *
 * The list is very long, so making more than one pass is prohibitively expensive.
 *
 * Do this in constant space and in one pass.
 *
 * #google #medium
 */
public class Day26 {

  public static void main(String[] args) {
    ListNode<Integer> head = new ListNode<>(1, new ListNode<>(2, new ListNode<>(3, new ListNode<>(4))));
    System.out.println("Original : ");
    printLinkedList(head);

    // k = 1, delete last
    // k = 2, delete second last
    //....
    int k = 1;
    head = deleteKthLast(head, k);
    System.out.println("After deletion : ");
    printLinkedList(head);
  }

  private static ListNode<Integer> deleteKthLast(ListNode<Integer> head, int k) {
    if (head == null) return null;

    ListNode<Integer> ptr = head;
    while (k > 0) {
      ptr = ptr.next;
      k--;
    }

    // deleting 1st element of the list
    if (ptr == null) {
      ListNode<Integer> newHead = head.next;
      head.next = null;
      return newHead;
    }

    ListNode<Integer> backPtr = head;
    while (ptr.next != null) {
      ptr = ptr.next;
      backPtr = backPtr.next;
    }

    backPtr.next = backPtr.next.next;
    return head;

  }

  private static void printLinkedList(ListNode<Integer> head) {
    while (head != null) {
      System.out.print(head.data + " -> ");
      head = head.next;
    }
    System.out.println("X");
  }
}
