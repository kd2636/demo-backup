package com.kd.daily.coding.problems;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

/**
 * You are given an M by N matrix consisting of booleans that represents a board. Each True boolean represents a wall.
 * Each False boolean represents a tile you can walk on.
 *
 * Given this matrix, a start coordinate, and an end coordinate, return the minimum number of steps required to reach
 * the end coordinate from the start. If there is no possible path, then return null. You can move up, left, down, and right.
 * You cannot move through walls. You cannot wrap around the edges of the board.
 *
 * For example, given the following board:
 *
 * [[f, f, f, f],
 * [t, t, f, t],
 * [f, f, f, f],
 * [f, f, f, f]]
 * and start = (3, 0) (bottom left) and end = (0, 0) (top left), the minimum number of steps required to reach the end is 7,
 * since we would need to go through (1, 2) because there is a wall everywhere else on the second row.
 */
public class Day23 {

  public static void main(String[] args) {
    // false : no wall
    // true : wall present
    boolean[][] matrix = {
        {false, false, false, false},
        {true, true, false, true},
        {false, false, false, false},
        {false, false, false, false}
    };

    int[] start = {3, 0};
    int[] end = {0, 0};

    int minSteps = getMinSteps(matrix, start, end);
    System.out.println(minSteps);
  }

  /**
   * DFS solution
   */
//  private static int getMinSteps(boolean[][] matrix, int[] start, int[] end) {
//    Set<String> visited = new HashSet<>();
//    return getMinStepsHelper(matrix, end, start[0], start[1], visited);
//  }
//
//  private static int getMinStepsHelper(boolean[][] matrix, int[] end, int i, int j, Set<String> visited) {
//    if (i == end[0] && j == end[1]) {
//      return 0;
//    } else {
//      int minUp = -1;
//      int minDown = -1;
//      int minLeft = -1;
//      int minRight = -1;
//
//      int up = i - 1;
//      int down = i + 1;
//      int left = j - 1;
//      int right = j + 1;
//
//      visited.add(i + "-" + j);
//
//      // up
//      if(i != 0 && !matrix[up][j] && !visited.contains(up + "-" + j)) {
//        minUp = getMinStepsHelper(matrix, end, up, j, visited);
//      }
//
//      // down
//      if(i != matrix.length - 1 && !matrix[down][j] && !visited.contains(down + "-" + j)) {
//        minDown = getMinStepsHelper(matrix, end, down, j, visited);
//      }
//
//      // left
//      if(j != 0 && !matrix[i][left] && !visited.contains(i + "-" + left)) {
//        minLeft = getMinStepsHelper(matrix, end,  i, left, visited);
//      }
//
//      // right
//      if(j != matrix[0].length - 1 && !matrix[i][right] && !visited.contains(i + "-" + right)) {
//        minRight = getMinStepsHelper(matrix, end,  i, right, visited);
//      }
//
//      visited.remove(i + "-" + j);
//
//      int min = Integer.MAX_VALUE;
//      if (minUp != -1) {
//        min = Integer.min(min, minUp);
//      }
//      if (minDown != -1) {
//        min = Integer.min(min, minDown);
//      }
//      if (minLeft != -1) {
//        min = Integer.min(min, minLeft);
//      }
//      if (minRight != -1) {
//        min = Integer.min(min, minRight);
//      }
//
//      if (min == Integer.MAX_VALUE) {
//        return -1;
//      } else {
//        return min + 1;
//      }
//    }
//  }

  /**
   * BFS soln. BFS gives shortest path in unweighted graph.
   */
  private static int getMinSteps(boolean[][] matrix, int[] start, int[] end) {
    Queue<Integer[]> queue = new LinkedList<>();
    queue.add(Arrays.asList(start[0], start[1], 0).toArray(Integer[]::new));
    Set<String> visited = new HashSet<>();
    visited.add(start[0] + "-" + start[1]);
    while (!queue.isEmpty()) {
      Integer[] curr = queue.poll();
      if (curr[0] == end[0] && curr[1] == end[1]) {
        return curr[2];
      } else {
        int i = curr[0];
        int j = curr[1];

        int up = i - 1;
        int down = i + 1;
        int left = j - 1;
        int right = j + 1;

        // up
        if(i != 0 && !matrix[up][j] && !visited.contains(up + "-" + j)) {
          queue.add(new Integer[]{up, j, curr[2] + 1});
          visited.add(up + "-" + j);
        }

        // down
        if(i != matrix.length - 1 && !matrix[down][j] && !visited.contains(down + "-" + j)) {
          queue.add(new Integer[]{down, j, curr[2] + 1});
          visited.add(down + "-" + j);
        }

        // left
        if(j != 0 && !matrix[i][left] && !visited.contains(i + "-" + left)) {
          queue.add(new Integer[]{i, left, curr[2] + 1});
          visited.add(i + "-" + left);
        }

        // right
        if(j != matrix[0].length - 1 && !matrix[i][right] && !visited.contains(i + "-" + right)) {
          queue.add(new Integer[]{i, right, curr[2] + 1});
          visited.add(i + "-" + right);
        }
      }
    }
    return -1;
  }
}
