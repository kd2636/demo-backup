package com.kd.utils;

public class TrieNode {

  public Character c;
  public boolean isEndOfWord;
  public TrieNode[] children;

  public TrieNode() {
    children = new TrieNode[26];
  }

  public TrieNode(Character c) {
    this.c = c;
    children = new TrieNode[26];
  }

  public TrieNode(Character c, boolean isEndOfWord) {
    this.c = c;
    this.isEndOfWord = isEndOfWord;
    children = new TrieNode[26];
  }
}
