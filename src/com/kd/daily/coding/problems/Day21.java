package com.kd.daily.coding.problems;

import java.util.Arrays;

/**
 * Given an array of time intervals (start, end) for classroom lectures (possibly overlapping), find the minimum number of rooms required.
 *
 * For example, given [(30, 75), (0, 50), (60, 150)], you should return 2.
 *
 * #snapchat #easy
 */
public class Day21 {

  public static void main(String[] args) {
    //int[][] intervals = {{30, 75}, {0, 50}, {60, 150}};
    //int[][] intervals = {{0, 30}, {5, 10}, {15, 20}};
    int[][] intervals = {{7, 10}, {2, 1}, {15, 20}};

    int maxClassrooms = getMaxClassrooms(intervals);
    System.out.println(maxClassrooms);
  }


  /**
   * Uses 2 pointers. sorting.
   * Time : O(nlogn)
   * Space : O(n)
   *
   */
//  private static int getMaxClassrooms(int[][] intervals) {
//    int n = intervals.length;
//    int[] startTimes = new int[n];
//    int[] endTimes = new int[n];
//
//    for (int i = 0; i < n; i++) {
//      startTimes[i] = intervals[i][0];
//      endTimes[i] = intervals[i][1];
//    }
//
//    Arrays.sort(startTimes);
//    Arrays.sort(endTimes);
//    int currClassCount = 0;
//    int max = 0;
//    int startPointer = 0;
//    int endPointer = 0;
//    while (startPointer < n && endPointer < n) {
//      if (startTimes[startPointer] < endTimes[endPointer]) {
//        currClassCount++;
//        startPointer++;
//      } else {
//        currClassCount--;
//        endPointer++;
//      }
//      max = Math.max(max, currClassCount);
//    }
//    return max;
//  }

  /**
   * create a timeArray from o to max n possible (let's say 10^6)
   *
   * Time : O(K) , k-> max possible time
   * Space : O(K)
   */
  private static int getMaxClassrooms(int[][] intervals) {

    int n = intervals.length;
    int k = (int)10e6 + 1;

    int[] timeSeries = new int[k];

    for (int[] interval : intervals) {
      timeSeries[interval[0]]++;
      timeSeries[interval[1]]--;
    }

    int max = 0;
    int currClassroomCount = 0;
    for (int i = 0; i < k; i++) {
      currClassroomCount = currClassroomCount + timeSeries[i];
      max = Math.max(max, currClassroomCount);
    }

    return max;
  }


}
