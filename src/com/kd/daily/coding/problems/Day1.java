package com.kd.daily.coding.problems;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Given a list of numbers and a number k, return whether any two numbers from the list add up to k.
 *
 * For example, given [10, 15, 3, 7] and k of 17, return true since 10 + 7 is 17.
 *
 * Bonus: Can you do this in one pass?
 *
 * #google
 */
public class Day1 {
  public static void main(String[] args) {
    int[] arr = {10, 15, 3, 7};
    //int[] arr = {};
    //int[] arr = {17, 0};
    //int[] arr = {17};
    //int[] arr = {5,1,1,2,6,7,11};
    //int[] arr = {-17, 17, 5};
    int k = 17;

    Day1 day1 = new Day1();
    boolean res = day1.hasPairWithSum(arr, k);
    System.out.println("Result - " + res);
  }

//  // Brute Force - O(n^2)
//  private boolean hasPairWithSum(int[] arr, int k) {
//    int n = arr.length;
//    for (int i = 0; i < n; i++) {
//      for (int j = i + 1; j < n; j++) {
//        if (arr[i] + arr[j] == k) {
//          return true;
//        }
//      }
//    }
//    return false;
//  }

//  // By Sorting, 2 pointer approach - O(nlogn)
//  private boolean hasPairWithSum(int[] arr, int k) {
//    Arrays.sort(arr);
//    int i = 0;
//    int j = arr.length - 1;
//    while (i < j) {
//      if (arr[i] + arr[j] == k) return true;
//      else if (arr[i] + arr[j] < k) i++;
//      else j--;
//    }
//    return false;
//  }

//  // By using set - O(n)
//  private boolean hasPairWithSum(int[] arr, int k) {
//    Set<Integer> set = new HashSet<>();
//    for (int a : arr) {
//      set.add(a);
//    }
//
//    for (int a : arr) {
//      if (set.contains(k - a)) return true;
//    }
//    return false;
//  }

  // By using set - O(n), single pass
  private boolean hasPairWithSum(int[] arr, int k) {
    Set<Integer> set = new HashSet<>();
    for (int a : arr) {
      if (set.contains(k - a)) return true;
      else set.add(a);
    }
    return false;
  }


}
