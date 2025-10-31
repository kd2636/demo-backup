package com.kd.daily.coding.problems;

/**
 * You are given an array of non-negative integers that represents a two-dimensional elevation map where each element
 * is unit-width wall and the integer is the height. Suppose it will rain and all spots between two walls get filled up.
 *
 * Compute how many units of water remain trapped on the map in O(N) time and O(1) space.
 *
 * For example, given the input [2, 1, 2], we can hold 1 unit of water in the middle.
 *
 * Given the input [3, 0, 1, 3, 0, 5], we can hold 3 units in the first index, 2 in the second,
 * and 3 in the fourth index (we cannot hold 5 since it would run off to the left), so we can trap 8 units of water.
 *
 * #facebook #medium
 * #rain-water-trapping
 */
public class Day30 {

  public static void main(String[] args) {
    int[] elevations = {2, 1, 2};
    //int[] elevations = {3, 0, 1, 3, 0, 5};

    System.out.println(rainWaterTrapped(elevations));
  }

  /**
   * Time : O(n)
   * Space : O(n)
   */
//  private static int rainWaterTrapped(int[] elevations) {
//    if (elevations == null || elevations.length == 0) return 0;
//    int n = elevations.length;
//
//    int[] prefix = new int[n];
//    int[] suffix = new int[n];
//
//    prefix[0] = elevations[0];
//    for (int i = 1; i < n; i++) {
//      prefix[i] = Math.max(prefix[i-1], elevations[i]);
//    }
//
//    suffix[n - 1] = elevations[n - 1];
//    for (int i = n - 2; i >= 0; i--) {
//      suffix[i] = Math.max(suffix[i + 1], elevations[i]);
//    }
//
//    int sum = 0;
//    for (int i = 1; i < n - 1; i++) {
//      int curr = Math.min(prefix[i], suffix[i]) - elevations[i];
//      sum = sum + curr;
//    }
//    return sum;
//  }

  /**
   * Time : O(n)
   * Space : O(1)
   * https://www.youtube.com/watch?v=ZI2z5pq0TqA
   */
  private static int rainWaterTrapped(int[] elevations) {
    if (elevations == null || elevations.length == 0) return 0;
    int n = elevations.length;

    int l = 1;
    int r = n - 2;
    int leftMax = elevations[0];
    int rightMax = elevations[n - 1];
    int res = 0;
    while (l <= r) {
      if (leftMax < rightMax) {
        leftMax = Math.max(leftMax, elevations[l]);
        res = res + (leftMax - elevations[l]);
        l++;
      } else {
        rightMax = Math.max(rightMax, elevations[r]);
        res = res + (rightMax - elevations[r]);
        r--;
      }
    }
    return res;
  }
}
