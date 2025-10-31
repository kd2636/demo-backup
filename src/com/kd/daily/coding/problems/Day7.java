package com.kd.daily.coding.problems;

/**
 * Given the mapping a = 1, b = 2, ... z = 26, and an encoded message, count the number of ways it can be decoded.
 *
 * For example, the message '111' would give 3, since it could be decoded as 'aaa', 'ka', and 'ak'.
 *
 * You can assume that the messages are decodable. For example, '001' is not allowed.
 *
 * #facebook
 */
public class Day7 {

  // Method 1 - Recursive appraoch with static gloabl counter
//  public static int count = 0;
//  public static void main(String[] args) {
//    String s = "111";
//
//    count = 0;
//    countEncodings(s);
//    System.out.println(count);
//  }
//
//  private static void countEncodings(String s) {
//    if (s == null || s.isEmpty()) {
//      return;
//    }
//    countEncodingsHelper(s);
//  }
//
//
//  private static void countEncodingsHelper(String s) {
//    if (s.isEmpty()) {
//      count++;
//    } else {
//      // try with 1 character
//      String sub = s.substring(0, 1);
//      int val = Integer.parseInt(sub);
//      if (val != 0) {
//        countEncodingsHelper(s.substring(1));
//      }
//
//      // try with 2 character
//      if (s.length() >= 2) {
//        sub = s.substring(0, 2);
//        val = Integer.parseInt(sub);
//        if (val > 0 && val <= 26) {
//          countEncodingsHelper(s.substring(2));
//        }
//      }
//    }
//  }



  // Method 2 - Recursive approach where the recursive method returns the count
  // TODO : implement a DP solution
  public static void main(String[] args) {
    String s = "111";

    System.out.println(countEncodings(s));
  }

  private static int countEncodings(String s) {
    if (s == null || s.isEmpty()) {
      return 1;
    }

    int p1Count = 0;
    int p2Count = 0;

    //try with 1 character
    String sub = s.substring(0, 1);
    int val = Integer.parseInt(sub);
    if (val != 0) {
      p1Count = countEncodings(s.substring(1));
    }

    // try with 2 character
    if (s.length() >= 2) {
      sub = s.substring(0, 2);
      val = Integer.parseInt(sub);
      if (val > 0 && val <= 26) {
        p2Count = countEncodings(s.substring(2));
      }
    }

    return p1Count + p2Count;

  }
}
