package com.kd.daily.coding.problems;

/**
 * Run-length encoding is a fast and simple method of encoding strings.
 * The basic idea is to represent repeated successive characters as a single count and character.
 * For example, the string "AAAABBBCCDAA" would be encoded as "4A3B2C1D2A".
 *
 * Implement run-length encoding and decoding. You can assume the string to be encoded
 * have no digits and consists solely of alphabetic characters. You can assume the string to be decoded is valid.
 *
 * #amazon #easy
 */
public class Day29 {

  public static void main(String[] args) {
    String s = "AAAABBBCCDAA";

    String encode = encode(s);
    System.out.println("Encoded string : " + encode);

    String decode = decode(encode);
    System.out.println("Decoded string : " + decode);
  }

  private static String encode(String s) {
    if (s == null || s.isEmpty()) {
      return s;
    }

    int count = 1;
    StringBuilder sb = new StringBuilder();
    char prevChar = s.charAt(0);
    for (int i = 1; i < s.length(); i++) {
      if (s.charAt(i) != prevChar) {
        sb.append(String.valueOf(count));
        sb.append(prevChar);
        count = 1;
        prevChar = s.charAt(i);
      } else {
        count++;
      }
    }

    sb.append(String.valueOf(count));
    sb.append(prevChar);
    return sb.toString();
  }
  private static String decode(String s) {
    StringBuilder result = new StringBuilder();
    StringBuilder num = new StringBuilder();
    for (int i = 0; i < s.length(); i++) {
      if (isDigit(s.charAt(i))) {
        num.append(s.charAt(i));
      } else {
        int n = Integer.parseInt(num.toString());
        char c = s.charAt(i);
        for (int j = 0; j < n; j++) {
          result.append(c);
        }
        num = new StringBuilder();
      }
    }
    return result.toString();
  }

  private static boolean isDigit(char c) {
    return c>=48 && c<=57;
  }
}
