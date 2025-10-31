package com.kd.daily.coding.problems;

/**
 * Given an array of integers, find the first missing positive integer in linear time and constant space.
 * In other words, find the lowest positive integer that does not exist in the array.
 * The array can contain duplicates and negative numbers as well.
 *
 * For example, the input [3, 4, -1, 1] should give 2. The input [1, 2, 0] should give 3.
 *
 * You can modify the input array in-place.
 *
 * #stripe
 */
public class Day4 {

  public static void main(String[] args) {
    int[] arr = {3, 4, -1, 1}; // 2
    //int[] arr = {1, 2, 0}; // 3
    //int[] arr = {-1, 0, 1, 2, 3}; //4
    //int[] arr = {-1, 0, 2, 3, 4}; // 1
    //int[] arr = {-1, 0, 1, 2, 4, 5}; // 3
    //int[] arr = {1, 2, 9}; // 3
    //int[] arr = {5, 4, 3, 2, 1}; // 6
    //int[] arr = {5, 4, 0, 2, 1}; // 6

    int res = firstMissingPositiveInteger(arr);
    System.out.println(res);
  }


  private static int firstMissingPositiveInteger(int[] arr) {

    for (int i = 0; i < arr.length; i++) {
      while (arr[i] > 0 && arr[i] <= arr.length && arr[i] != i + 1) {
        swap(arr[i] - 1, i, arr);
      }
    }

    for (int i = 0; i < arr.length; i++) {
      if (arr[i] != i + 1) {
        return i + 1;
      }
    }

    return arr.length + 1;
  }

  private static void swap(int i, int j, int[] arr) {
    int temp = arr[i];
    arr[i] = arr[j];
    arr[j] = temp;
  }
}
