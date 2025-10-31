package com.kd.utils;

import java.util.HashSet;
import java.util.Set;

public class Sol5 {

  /**
   *
   * Given an integer array nums, return true if any value appears more than once in
   * the array, otherwise return false.
   * Example 1:
   * Input: nums = [1, 2, 3, 3]
   * Output: true
   */
  public static void main(String[] args) {
    int[] nums = new int[]{1, 2, 3, 3};

    System.out.println(hasDuplicates(nums));
  }

  private static boolean hasDuplicates(int[] nums) {
    Set<Integer> set = new HashSet<>();
    for (int num : nums) {
      if (set.contains(num)) {
        return true;
      } else {
        set.add(num);
      }
    }
    return false;
  }
}
