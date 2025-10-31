package com.kd.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


/**
 * list of numbers
 * 1,0,0,4,3,4
 * 4
 * 1, 3
 * 2, 2
 * 0, 4
 */
public class Demo {

  public static void main(String[] args) {

    List<Integer> nums = Arrays.asList(1, 0, 2, 3, 4);
    int target = 4;
    System.out.println(getPairs(nums, target));
  }

//  private static List<List<Integer>> getPairs(List<Integer> nums, int target) {
//    List<List<Integer>> ans = new ArrayList<>();
//    for (int i = 0; i < nums.size(); i++) {
//      for (int j = i; j < nums.size(); j++) {
//        if (nums.get(i) + nums.get(j) == target) {
//          ans.add(Arrays.asList(nums.get(i), nums.get(j)));
//        }
//      }
//    }
//    return ans;
//  }

  /**
   * 1,0,4,3,4
   * <p>
   * set - 1, 0, 4, 3,
   *
   * @param nums
   * @param target
   * @return
   */

  private static List<List<Integer>> getPairs(List<Integer> nums, int target) {
    List<List<Integer>> ans = new ArrayList<>();
    Set<Integer> set = new HashSet<>();
    for (int num : nums) {
      set.add(num);
      if (set.contains(target - num)) {
        ans.add(Arrays.asList(target - num, num));
      }
    }
    return ans;
  }
}

