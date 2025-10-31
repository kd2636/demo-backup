package com.kd.daily.coding.problems;

import com.kd.utils.TrieNode;

import java.util.ArrayList;
import java.util.List;

/**
 * Implement an autocomplete system.
 * That is, given a query string s and a set of all possible query strings, return all strings in the set that have s as a prefix.
 *
 * For example, given the query string de and the set of strings [dog, deer, deal], return [deer, deal].
 *
 * Hint: Try preprocessing the dictionary into a more efficient data structure to speed up queries.
 *
 * #twitter #medium
 */
public class Day11 {

  public static void main(String[] args) {
    String[] dict = {"ran", "ram", "run", "dog", "deer", "deal", "de", "app", "apple", "apt", "apply", "applicable", "rain", "a", "army"};
    String searchQuery = "app";

    TrieNode root = buildTrie(dict);
    List<String> res = getMatchingResults(searchQuery, root);
    System.out.println(res);
  }

  private static TrieNode buildTrie(String[] dict) {
    if (dict == null || dict.length == 0) {
      return null;
    }

    TrieNode root = new TrieNode('*');
    for (String word : dict) {
      addWordToTrie(word, root);
    }
    return root;
  }

  private static void addWordToTrie(String word, TrieNode root) {
    if (word == null || word.isBlank()) {
      return ;
    }
    TrieNode ptr = root;
    for (char c : word.toCharArray()) {
      int charIndex = c - 'a';
      if (ptr.children[charIndex] == null) {
        ptr.children[charIndex] = new TrieNode(c);
      }
      ptr = ptr.children[charIndex];
    }
    ptr.isEndOfWord = true;
  }

  private static List<String> getMatchingResults(String searchQuery, TrieNode root) {
    List<String> result = new ArrayList<>();
    TrieNode ptr = root;
    for (char c : searchQuery.toCharArray()) {
      int charIndex = c - 'a';
      if (ptr.children[charIndex] == null) {
        // no elements with that prefix, returning empty list
        return result;
      }
      ptr = ptr.children[charIndex];
    }

    StringBuilder sb = new StringBuilder();
    sb.append(searchQuery);
    traverseTrie(ptr, result, sb);
    return result;
  }

  private static void traverseTrie(TrieNode ptr, List<String> result, StringBuilder sb) {
    if (ptr != null) {
      if (ptr.isEndOfWord) {
        result.add(sb.toString());
      }
      for (TrieNode child : ptr.children) {
        if (child != null) {
          sb.append(child.c);
          traverseTrie(child, result, sb);
          sb.setLength(sb.length() - 1);
        }
      }
    }
  }

}
