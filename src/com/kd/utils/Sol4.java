package com.kd.utils;

public class Sol4 {

  /**
   * Given two strings s and t, return true if the two strings are anagrams of each
   * other, otherwise return false. An anagram is a string that contains the exact same
   * characters as another string, but the order of the characters can be different.
   * Example 1: Input: s = "racecar", t = "carrace" Output: true
   *
   */

  public static void main(String[] args) {
    String s = "racecar";
    String t = "carrace";

    System.out.println(areAnagrams(s, t));
  }

  private static boolean areAnagrams(String s, String t) {
    if (s == null && t == null) return true;
    if (s == null || t == null) return false;
    if (s.length() != t.length()) return false;
    if (s.equals(t)) return true;

    // assuming lower case alphabets only, can modify the soln if not the case
    int[] freq = new int[26];
    for (char c : s.toCharArray()) {
      freq[c - 'a']++;
    }

    for (char c : t.toCharArray()) {
      freq[c - 'a']--;
      if (freq[c - 'a'] < 0) return false;
    }

    return true;
  }
}
