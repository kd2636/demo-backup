package com.kd.daily.coding.problems;

import java.util.ArrayList;
import java.util.List;

/**
 * Write an algorithm to justify text. Given a sequence of words and an integer line length k,
 * return a list of strings which represents each line, fully justified.
 *
 * More specifically, you should have as many words as possible in each line.
 * There should be at least one space between each word. Pad extra spaces when necessary so that each line has exactly length k.
 * Spaces should be distributed as equally as possible, with the extra spaces, if any, distributed starting from the left.
 *
 * If you can only fit one word on a line, then you should pad the right-hand side with spaces.
 *
 * Each word is guaranteed not to be longer than k.
 *
 * For example, given the list of words ["the", "quick", "brown", "fox", "jumps", "over", "the", "lazy", "dog"] and k = 16,
 * you should return the following:
 *
 * ["the  quick brown", # 1 extra space on the left
 * "fox  jumps  over", # 2 extra spaces distributed evenly
 * "the   lazy   dog"] # 4 extra spaces distributed evenly
 *
 * #palantir #medium
 *
 * https://leetcode.com/problems/text-justification/description/
 */
public class Day28 {

  public static void main(String[] args) {
//    String[] words = {"the", "quick", "brown", "fox", "jumps", "over", "the", "lazy", "dog", "kushagra"};
//    int k = 16;
//    String[] words = {"Science","is","what","we","understand","well","enough","to","explain","to","a","computer.","Art","is","everything","else","we","do"};
//    int k = 20;
    String[] words = {"This", "is", "an", "example", "of", "text", "justification."};
    int k = 16;

    List<String> res = justifyText(words, k);
    for (String line : res) {
      System.out.println(line);
    }
  }

  private static List<String> justifyText(String[] words, int k) {
    List<String> res = new ArrayList<>();
    List<String> lineWords = new ArrayList<>();
    lineWords.add(words[0]);
    int lineWordsLength = words[0].length();
    for (int i = 1; i < words.length; i++) {
      String word = words[i];
      if (lineWordsLength + word.length() + 1 <= k) {
        lineWords.add(word);
        lineWordsLength = lineWordsLength + 1 + word.length();
      } else {
        // line is complete, add the required and reset variables
        res.add(buildLine(k, lineWordsLength, lineWords));
        lineWordsLength = word.length();
        lineWords = new ArrayList<>();
        lineWords.add(word);
      }
    }
    res.add(buildLine(k, lineWordsLength, lineWords));
    return res;
  }

  private static String buildLine(int k, int lineWordsLength, List<String> lineWords) {
    StringBuilder line = new StringBuilder();
    int diff = k - lineWordsLength;
    if (lineWords.size() == 1) {
      line.append(lineWords.get(0));
      line.append(" ".repeat(diff));
    } else {
      int equalSpace = diff / (lineWords.size() - 1);
      int extraSpace = diff % (lineWords.size() - 1);
      for (int j = 0; j < lineWords.size() - 1; j++) {
        line.append(lineWords.get(j));
        line.append(" ");
        line.append(" ".repeat(equalSpace));
        if (extraSpace > 0) {
          line.append(" ");
          extraSpace--;
        }
      }
      line.append(lineWords.get(lineWords.size() - 1));
    }
    return line.toString();
  }
}
