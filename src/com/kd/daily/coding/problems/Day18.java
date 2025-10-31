package com.kd.daily.coding.problems;

import java.util.Deque;
import java.util.LinkedList;

/**
 * Given an array of integers and a number k, where 1 <= k <= length of the array, compute the maximum values of each subarray of length k.
 *
 * For example, given array = [10, 5, 2, 7, 8, 7] and k = 3, we should get: [10, 7, 8, 8], since:
 *
 * 10 = max(10, 5, 2)
 * 7 = max(5, 2, 7)
 * 8 = max(2, 7, 8)
 * 8 = max(7, 8, 7)
 * Do this in O(n) time and O(k) space. You can modify the input array in-place and you do not need to store the results.
 * You can simply print them out as you compute them.
 *
 * #google #hard
 */
public class Day18 {

  public static void main(String[] args) {
//    int[] arr = {10, 5, 2, 7, 8, 7};
    int[] arr = {1,3,-1,-3,5,3,6,7};
    int k = 3;
    printSubArrayMax(arr, k);
  }

//  /**
//   * Not optimized soln
//   */
//  private static void printSubArrayMax(int[] arr, int k) {
//    int max = Integer.MIN_VALUE;
//
//    int start = 0;
//    int end = start + k - 1;
//    for (int i = 0; i <= k; i++) {
//      max = Math.max(arr[i], max);
//    }
//    System.out.println(max);
//    while (end < arr.length - 1) {
//      int prevStart = arr[start];
//      start++;
//      end++;
//      if (prevStart > arr[end]) {
//        if (prevStart == max) {
//          max = Integer.MIN_VALUE;
//          for (int i = start; i <= end; i++) {
//            max = Math.max(arr[i], max);
//          }
//        }
//      } else if (prevStart < arr[end]){
//        max = Math.max(max, arr[end]);
//      }
//      System.out.println(max);
//    }
//  }


  // Option 2 : use priority queue, not the most optimal

  // Option 3 : use dequeue (https://jadi.net/wp-content/uploads/2017/07/competetive-programmers-handbook.pdf#page=91)
  // https://leetcode.com/problems/sliding-window-maximum (check comments)
  /**
   * Uses a dequeue.
   * Time : O(n), Space : O(k)
   */
  private static void printSubArrayMax(int[] arr, int k) {
    Deque<Integer> deque = new LinkedList<>();
    int count = 0;
    for (int i = 0; i < arr.length; i++) {
      while(!deque.isEmpty() && deque.peekLast() < arr[i]) {
        deque.removeLast();
      }
      count++;

      deque.addLast(arr[i]);
      if (count >= k) {

        if (count > k && (deque.peekFirst() == arr[i - k])) {
          deque.removeFirst();
        }
        System.out.println(deque.peekFirst());
      }
    }
  }
}
