package com.kd.daily.coding.problems;

import com.kd.utils.TrieNode;

import java.util.ArrayList;
import java.util.List;

/**
 * Given a dictionary of words and a string made up of those words (no spaces),
 * return the original sentence in a list. If there is more than one possible reconstruction, return any of them.
 * If there is no possible reconstruction, then return null.
 *
 * For example, given the set of words 'quick', 'brown', 'the', 'fox', and the string "thequickbrownfox",
 * you should return ['the', 'quick', 'brown', 'fox'].
 *
 * Given the set of words 'bed', 'bath', 'bedbath', 'and', 'beyond', and the string "bedbathandbeyond",
 * return either ['bed', 'bath', 'and', 'beyond] or ['bedbath', 'and', 'beyond'].
 *
 * #microsoft #medium
 */
public class Day22 {

  public static void main(String[] args) {
//    String[] dictionary = {"quick", "brown", "the", "fox"};
//    String sentence = "thequickbrownfox";

    String[] dictionary = {"bed", "bath", "bedbath", "and", "beyond"};
    String sentence = "bedbathandbeyond";

    List<String> words = getWords(dictionary, sentence);
    System.out.println(words);
  }

  private static List<String> getWords(String[] dictionary, String sentence) {
    TrieNode root = buildTrie(dictionary);

    List<List<String>> res = new ArrayList<>();
    List<String> list = new ArrayList<>();
    getWordHelper(0, sentence, root, list, res);
    System.out.println(res);
    return res.isEmpty() ? null : res.get(0);
  }

  private static void getWordHelper(int i, String sentence, TrieNode root, List<String> list, List<List<String>> res) {
    if (i == sentence.length()) {
      res.add(new ArrayList<>(list));
    } else {
      StringBuilder sb = new StringBuilder();
      TrieNode ptr = root;
      while (i < sentence.length()) {
        int index = sentence.charAt(i) - 'a';
        if (ptr.children[index] != null) {
          ptr = ptr.children[index];
          sb.append(ptr.c);
          if (ptr.isEndOfWord) {
            list.add(sb.toString());
            getWordHelper(i+1, sentence, root, list, res);
            list.remove(list.size() - 1);
          }
        } else {
          return ;
        }
        i++;
      }
    }
  }

  private static TrieNode buildTrie(String[] words) {
    TrieNode root = new TrieNode('*');
    for (String word : words) {
      addWordToTrie(word, root);
    }
    return root;
  }

  private static void addWordToTrie(String word, TrieNode ptr) {
    for (char c : word.toCharArray()) {
      int index = c - 'a';
      if (ptr.children[index] != null) {
        ptr = ptr.children[index];
      } else {
        TrieNode newNode = new TrieNode(c);
        ptr.children[index] = newNode;
        ptr = newNode;
      }
    }
    ptr.isEndOfWord = true;
  }


}
