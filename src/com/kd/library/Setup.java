package com.kd.library;

import java.util.ArrayList;
import java.util.List;

public class Setup {

  public static List<Transaction> example1() {

    List<Transaction> transactions = new ArrayList<>();

    transactions.add(new Transaction("LIB", "Ace", "B1", 5));
    transactions.add(new Transaction("Ace", "Bob", "B1", 7));
    transactions.add(new Transaction("Bob", "LIB", "B1", 0));

    return transactions;
  }

  public static List<Transaction> example2() {

    List<Transaction> transactions = new ArrayList<>();

    transactions.add(new Transaction("LIB", "Ace", "B1", 5));
    transactions.add(new Transaction("Ace", "Bob", "B1", 7));
    transactions.add(new Transaction("Bob", "LIB", "B1", 0));

    transactions.add(new Transaction("LIB", "Dave", "B2", 1));
    transactions.add(new Transaction("Dave", "Eve", "B2", 3));
    transactions.add(new Transaction("Eve", "LIB", "B2", 0));

    transactions.add(new Transaction("LIB", "Bob", "B3", 14));
    transactions.add(new Transaction("Bob", "LIB", "B3", 0));

    transactions.add(new Transaction("LIB", "Ace", "B4", 5));
    transactions.add(new Transaction("Ace", "Bob", "B4", 3));
    transactions.add(new Transaction("Bob", "Chi", "B4", 4));
    transactions.add(new Transaction("Chi", "Ace", "B4", 5));

    transactions.add(new Transaction("LIB", "Ace", "B5", 15));

    transactions.add(new Transaction("Ace", "LIB", "B4", 0));

    return transactions;

  }
}
