package com.kd.daily.coding.problems;

/**
 * A builder is looking to build a row of N houses that can be of K different colors.
 * He has a goal of minimizing cost while ensuring that no two neighboring houses are of the same color.
 *
 * Given an N by K matrix where the nth row and kth column represents the cost to build the nth house with kth color,
 * return the minimum cost which achieves this goal.
 *
 * #facebook #medium
 */
public class Day19 {
  public static void main(String[] args) {
//    int[][] arr = {{14, 2, 11}, {11, 14, 5}, {14, 3, 10}};
    int[][] arr = {
        {10, 15, 20, 25, 30},
        {12, 18, 15, 22, 28},
        {15, 10, 20, 30, 25},
        {20, 25, 30, 10, 15},
        {18, 22, 12, 20, 30},
        {25, 20, 15, 18, 12}
    };

    int ans = getMinCost(arr);
    System.out.println(ans);
  }

  /**
   * 2D DP soln
   * Time   : O(nkk)
   * Space  : O(nk)
   *
   * Space can be reduce to O(n) by not saving all the rows, just keep the last row in memory.
   * https://codinginterviewsmadesimple.substack.com/p/solutionproblem-17-minimum-cost-of
   *
   */
//  private static int getMinCost(int[][] arr) {
//    int n = arr.length;
//    int k = arr[0].length;
//
//    int[][] dp = new int[n][k];
//
//    for (int j = 0; j < k; j++) {
//      dp[0][j] = arr[0][j];
//    }
//
//
//    for (int i = 1; i < n; i++) {
//      for (int j = 0; j < k; j++) {
//        dp[i][j] = arr[i][j] + getMinValue(dp, i - 1, k, j);
//      }
//    }
//
//    return getMinValue(dp, n -1, k, -1);
//  }
//
//  private static int getMinValue(int[][] dp, int row, int k, int toExclude) {
//    int min = Integer.MAX_VALUE;
//    for (int i = 0; i < k; i++) {
//      if (i != toExclude) {
//        min = Math.min(min, dp[row][i]);
//      }
//    }
//    return min;
//  }

  /**
   * Optimizing above for time. We don't need that extra k looping at the end.
   * We also don't need the extra dp array.
   *
   * Time   : O(nk)
   * Space  : O(1)
   */
  private static int getMinCost(int[][] arr) {

    int n = arr.length;
    int k = arr[0].length;

    int lowestCost = 0;
    int lowestCostIndex = -1;
    int secondLowestCost = 0;

    //not required, can be done without it
//    int lowestCost = Integer.MAX_VALUE;
//    int lowestCostIndex = -1;
//    int secondLowestCost = Integer.MAX_VALUE;
//    for (int i = 0; i < k; i++) {
//      if (arr[0][i] < lowestCost) {
//        secondLowestCost = lowestCost;
//        lowestCost = arr[0][i];
//        lowestCostIndex = i;
//      } else if (arr[0][i] < secondLowestCost) {
//        secondLowestCost = arr[0][i];
//      }
//    }

    for (int i = 0; i < n; i++) {
      int newLowestCost = Integer.MAX_VALUE;
      int newLowestCostIndex = -1;
      int newSecondLowestCost = Integer.MAX_VALUE;
      for (int j = 0; j < k; j++) {
        int costij = 0;
        if (j != lowestCostIndex) {
          costij = lowestCost + arr[i][j];
        } else {
          costij = secondLowestCost + arr[i][j];
        }

        if (costij < newLowestCost) {
          newSecondLowestCost = newLowestCost;
          newLowestCost = costij;
          newLowestCostIndex = j;
        } else if (costij < newSecondLowestCost) {
          newSecondLowestCost = costij;
        }
      }
      lowestCost = newLowestCost;
      lowestCostIndex = newLowestCostIndex;
      secondLowestCost = newSecondLowestCost;
    }

    return lowestCost;
  }
}
