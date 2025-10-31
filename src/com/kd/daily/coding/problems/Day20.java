package com.kd.daily.coding.problems;

import com.kd.utils.ListNode;

/**
 * Given two singly linked lists that intersect at some point, find the intersecting node. The lists are non-cyclical.
 *
 * For example, given A = 3 -> 7 -> 8 -> 10 and B = 99 -> 1 -> 8 -> 10, return the node with value 8.
 *
 * In this example, assume nodes with the same value are the exact same node objects.
 *
 * Do this in O(M + N) time (where M and N are the lengths of the lists) and constant space.
 *
 * #google #easy
 */
public class Day20 {

  public static void main(String[] args) {
    ListNode<Integer> common = new ListNode<>(8, new ListNode<>(10));
    ListNode<Integer> list1 = new ListNode<>(3, new ListNode<>(7, common));
    ListNode<Integer> list2 = new ListNode<>(99, common);

    ListNode<Integer> intersection = getIntersection(list1, list2);
    if (intersection == null) {
      System.out.println("No intersection");
    } else {
      System.out.println("Intersecting at node - " + intersection.data);
    }
  }

  private static ListNode<Integer> getIntersection(ListNode<Integer> list1, ListNode<Integer> list2) {
    ListNode<Integer> ptr1 = list1;
    int size1 = 1;
    while (ptr1.next != null) {
      ptr1 = ptr1.next;
      size1++;
    }

    ListNode<Integer> ptr2 = list2;
    int size2 = 1;
    while (ptr2.next != null) {
      ptr2 = ptr2.next;
      size2++;
    }

    // not intersecting
    if (ptr1 != ptr2) return null;

    ListNode<Integer> small = size2 > size1 ? list1 : list2;
    ListNode<Integer> big = size2 > size1 ? list2 : list1;

    int diff = Math.abs(size2 - size1);

    while (diff > 0) {
      big = big.next;
      diff--;
    }

    while (small != null && big != null && small != big) {
      small = small.next;
      big = big.next;
    }

    return small == big ? small : null;
  }
}
