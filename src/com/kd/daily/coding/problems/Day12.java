package com.kd.daily.coding.problems;

import java.util.ArrayList;
import java.util.List;

/**
 * There exists a staircase with N steps, and you can climb up either 1 or 2 steps at a time.
 * Given N, write a function that returns the number of unique ways you can climb the staircase.
 * The order of the steps matters.
 *
 * For example, if N is 4, then there are 5 unique ways:
 *
 * 1, 1, 1, 1
 * 2, 1, 1
 * 1, 2, 1
 * 1, 1, 2
 * 2, 2
 * What if, instead of being able to climb 1 or 2 steps at a time,
 * you could climb any number from a set of positive integers X?
 * For example, if X = {1, 3, 5}, you could climb 1, 3, or 5 steps at a time.
 *
 * #amazon #hard
 */
public class Day12 {

  public static void main(String[] args) {

    int n = 4;
    List<List<Integer>>[] dp = new List[n + 1];

//    List<List<Integer>> res = getWays(n, dp);
//    System.out.println("Output with 2 steps allowed 1 and 2 -");
//    System.out.println(res);

    // Follow up : when step are regulated by input
    int[] x = {1, 2, 3, 4};
    List<List<Integer>> res = getWaysWithX(n, x, dp);
    System.out.println("Output with X -");
    System.out.println(res);
  }

  private static List<List<Integer>> getWays(int n, List<List<Integer>>[] dp) {
    if (dp[n] != null) {
      return dp[n];
    }

    if (n == 0) {
      List<List<Integer>> res = new ArrayList<>();
      res.add(new ArrayList<>());
      dp[n] = res;
      return res;
    }

    List<List<Integer>> res = new ArrayList<>();
    List<List<Integer>> oneStepRes = getWays(n - 1, dp);
    for (List<Integer> way : oneStepRes) {
      List<Integer> wayClone = new ArrayList<>(way);
      wayClone.add(1);
      res.add(wayClone);
    }

    if (n > 1) {
      List<List<Integer>> twoStepRes = getWays(n - 2, dp);
      for (List<Integer> way : twoStepRes) {
        List<Integer> wayClone = new ArrayList<>(way);
        wayClone.add(2);
        res.add(wayClone);
      }
    }
    dp[n] = res;
    return res;
  }

  private static List<List<Integer>> getWaysWithX(int n, int[] x, List<List<Integer>>[] dp) {
    if (dp[n] != null) {
      return dp[n];
    }

    if (n == 0) {
      List<List<Integer>> res = new ArrayList<>();
      res.add(new ArrayList<>());
      dp[n] = res;
      return res;
    }

    List<List<Integer>> res = new ArrayList<>();
    for (int step : x) {
      if (n - step >= 0) {
        // valid step, take it
        List<List<Integer>> resDownstream = getWaysWithX(n - step, x, dp);
        for (List<Integer> way : resDownstream) {
          List<Integer> wayClone = new ArrayList<>(way);
          wayClone.add(step);
          res.add(wayClone);
        }
      }
    }

    return dp[n] = res;
  }
}
