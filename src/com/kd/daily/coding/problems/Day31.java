package com.kd.daily.coding.problems;

/**
 * The edit distance between two strings refers to the minimum number of character insertions, deletions, and substitutions
 * required to change one string to the other. For example, the edit distance between “kitten” and “sitting” is three:
 * substitute the “k” for “s”, substitute the “e” for “i”, and append a “g”.
 *
 * Given two strings, compute the edit distance between them.
 *
 * #google #easy
 *
 * #dp
 * https://leetcode.com/problems/edit-distance/description/
 * (leetcode medium)
 *
 * refer for all aproaches -
 * https://www.youtube.com/watch?v=fJaKO8FbDdo
 */
public class Day31 {

  public static void main(String[] args) {
    String word1 = "kitten";
    String word2 = "sitting";

//    String word1 = "intention";
//    String word2 = "execution";

//    String word1 = "horse";
//    String word2 = "ros";

//    String word1 = "";
//    String word2 = "";


    System.out.println(minSteps(word1, word2));
  }

  /**
   * DP soln with memorization (top-down approach).
   * TC : O(n * m)
   * Space : O(n * m) from DP matrix and O(n + m) from stack.
   *
   *
   * Refer video or leetcode for tabular (bottom-up) and space optimized approach
   */
  private static int minSteps(String word1, String word2) {
    Integer[][] dp = new Integer[word1.length()][word2.length()];
    return minStepsHelper(word1, word1.length() - 1, word2, word2.length() - 1, dp);
  }

  private static int minStepsHelper(String word1, int i, String word2, int j, Integer[][] dp) {
    if (i < 0) {
      return j + 1;
    } else if (j < 0) {
      return i + 1;
    } else {
      if (dp[i][j] != null) return dp[i][j];
      if (word1.charAt(i) == word2.charAt(j)) {
        return dp[i][j] = minStepsHelper(word1, i -1, word2, j - 1, dp);
      } else {
        return dp[i][j] = 1 + Math.min(minStepsHelper(word1, i, word2, j - 1, dp),
            Math.min(minStepsHelper(word1, i -1, word2, j, dp), minStepsHelper(word1, i - 1, word2, j - 1, dp)));
      }
    }
  }


}
