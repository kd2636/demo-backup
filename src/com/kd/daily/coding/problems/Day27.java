package com.kd.daily.coding.problems;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/**
 * Given a string of round, curly, and square open and closing brackets, return whether the brackets are balanced (well-formed).
 *
 * For example, given the string "([])[]({})", you should return true.
 *
 * Given the string "([)]" or "((()", you should return false.
 *
 * #facebook #easy
 */
public class Day27 {

  public static void main(String[] args) {
    String s = "([])[]({})";
//    String s = "([)]";
//    String s = "((()";

    System.out.println(isBalanced(s));
  }

  private static boolean isBalanced(String s) {
    if (s == null || s.isEmpty()) return true;
    Map<Character, Character> map = new HashMap<>();
    map.put(')', '(');
    map.put('}', '{');
    map.put(']', '[');

    Stack<Character> stack = new Stack<>();
    for (char c : s.toCharArray()) {
      if (c == '(' || c == '{' || c == '[') {
        stack.push(c);
      } else {
        if (stack.peek() == map.get(c)) {
          stack.pop();
        } else {
          return false;
        }
      }
    }
    return stack.isEmpty();
  }
}
