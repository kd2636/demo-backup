package com.kd.utils;

import java.util.HashSet;
import java.util.Set;

public class Sol {
  public static void main(String[] args) {
    char c = (char)65;
    System.out.println(c);
    //String s = "abcdeafgh";
    String s = "abcdefabc";
    int max = 0;
    for (int i = 0; i < s.length(); i++) {
      StringBuilder sb = new StringBuilder();
      for (int j = i; j < s.length();j++) {
        sb.append(s.charAt(j));
        if (hasDuplicates(new String(sb))) {
          break;
        } else {
          max = Math.max(max, sb.length());
        }
      }
    }
    System.out.println("max - " + max);

//    Map<Character, Integer> map = new HashMap<>();
//    int max = 0;
//    int currLength = 0;
//    for (int i = 0; i < s.length(); i++) {
//      if (map.containsKey(s.charAt(i))) {
//        int oldIndex = map.get(s.charAt(i));
//        currLength = i - oldIndex;
//      } else {
//        currLength++;
//      }
//      max = Math.max(max, currLength);
//      map.put(s.charAt(i), i);
//    }
//    System.out.println(max);
//  }


}

  private static boolean hasDuplicates(String s) {
    Set<Character> set = new HashSet<>();
    for (char c : s.toCharArray()) {
      set.add(c);
    }

    return set.size() != s.length();
  }
}
