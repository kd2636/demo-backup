package com.kd.daily.coding.problems;

import com.kd.utils.Utils;

/**
 * Given an array of integers, return a new array such that each element at index i of the
 * new array is the product of all the numbers in the original array except the one at i.
 *
 * For example, if our input was [1, 2, 3, 4, 5], the expected output would be [120, 60, 40, 30, 24].
 * If our input was [3, 2, 1], the expected output would be [2, 3, 6].
 *
 * Follow-up: what if you can't use division?
 *
 * #uber
 */
public class Day2 {
  public static void main(String[] args) {
    int[] arr = {1, 2, 3, 4, 5};
    //int[] arr = {3, 2, 1};
    //int[] arr = {3, 2};
    //int[] arr = {3, 1};
    //int[] arr = {3, 0};
    //int[] arr = {3};
    //int[] arr = {};
    //int[] arr = {1, 2, 3, 4, 5, 0};
    //int[] arr = {0, 0, 0, 0};
    //int[] arr = {0, 0, 0, 0, 5};

    Day2 day2 = new Day2();

    int[] res = day2.arrayWithProduct(arr);
    Utils.printArray(res);
  }

//  // Using division - O(n), will fail when any element is 0
//  private int[] arrayWithProduct(int[] arr) {
//    int product = 1;
//    for (int a : arr) {
//      product *= a;
//    }
//    int[] res = new int[arr.length];
//    for (int i = 0; i < arr.length; i++) {
//      res[i] = product / arr[i];
//    }
//    return res;
//  }

//  // Brute Force soln - O(n^2)
//  private int[] arrayWithProduct(int[] arr) {
//    if (arr == null || arr.length == 0 || arr.length == 1) return arr;
//
//    int n = arr.length;
//    int[] res = new int[n];
//    for (int i = 0; i < n; i++) {
//      int product = 1;
//      for (int j = 0; j < n; j++) {
//        if (i != j) {
//          product *= arr[j];
//        }
//      }
//      res[i] = product;
//    }
//    return res;
//  }

//  // Using prefix and postfix precomputed array - O(n)
//  // Extra space used for prefix and postfix
//  private int[] arrayWithProduct(int[] arr) {
//    if (arr == null || arr.length == 0 || arr.length == 1) return arr;
//
//    int n = arr.length;
//    int[] res = new int[n];
//    int[] prefix = new int[n];
//    int[] postfix = new int[n];
//
//    prefix[0] = arr[0];
//    for (int i = 1; i <n; i++) {
//      prefix[i] = prefix[i - 1] * arr[i];
//    }
//
//    postfix[n - 1] = arr[n - 1];
//    for (int i = n - 2; i >= 0; i--) {
//      postfix[i] = postfix[i + 1] * arr[i];
//    }
//
//    for (int i = 0; i < n; i++) {
//      if (i == 0) {
//        res[i] = postfix[i + 1];
//      } else if (i == n - 1) {
//        res[i] = prefix[i - 1];
//      } else {
//        res[i] = prefix[i - 1] * postfix[i + 1];
//      }
//    }
//    return res;
//  }

  // Space optimized approach of prefix and postfix soln.
  // Here we will use the result array for postfix, and then calulate prefix and update result on the fly.
  // Time - O(n), Extra space - O(1)
  private int[] arrayWithProduct(int[] arr) {
    if (arr == null || arr.length == 0 || arr.length == 1) return arr;

    int n = arr.length;
    int[] res = new int[n];

    // filling res with postfix
    res[n - 1] = arr[n - 1];
    for (int i = n - 2; i >= 0; i--) {
      res[i] = res[i+1] * arr[i];
    }

    // calculating prefix and updating res with final answer
    int prefix = 1;
    for (int i = 0; i < n; i++) {
      if (i == n - 1) {
        res[i] = prefix;
      } else {
        res[i] = prefix * res[i+1];
      }
      prefix = prefix * arr[i];
    }
    return res;
  }


}
