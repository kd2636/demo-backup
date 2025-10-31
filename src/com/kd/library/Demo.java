package com.kd.library;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class Demo {

  private static final int DAYS_THRESHOLD = 10;

  public static void main(String[] args) {
    //List<Transaction> transactions = Setup.example1();
    List<Transaction> transactions = Setup.example2();

    Map<String, List<Transaction>> transactionsByBook = transactions
        .stream()
        .collect(Collectors.groupingBy(Transaction::book));

    Map<String, Fine> finesByBook = getFinesByBook(transactionsByBook);

    Map<String, List<Fine>> finesByPerson = finesByBook.values()
        .stream()
        .collect(Collectors.groupingBy(Fine::payer));

    buildAns(finesByPerson);
  }

  private static void buildAns(Map<String, List<Fine>> finesByPerson) {
    List<String> ans = new ArrayList<>();
    finesByPerson.forEach((key, value) -> {
      String line = "";
      line = line + key + " : ";
      StringBuilder books = new StringBuilder();
      int totalAmount = 0;
      for (Fine fine : value) {
        totalAmount = totalAmount + fine.amount();
        books.append(fine.book());
        books.append(",");
      }
      line = line + totalAmount + " : ";
      books.setLength(books.length() - 1);
      line = line + books.toString();
      ans.add(line);
    });

    // printing ans
    ans.forEach(System.out::println);
  }


  private static Map<String, Fine> getFinesByBook(Map<String, List<Transaction>> transactionsByBook) {
    Map<String, Fine> finesByBook = new HashMap<>();
    for (Map.Entry<String, List<Transaction>> entry : transactionsByBook.entrySet()) {
      int daysOut = 0;
      String finePayer = null;
      for (Transaction transaction : entry.getValue()) {
        if (transaction.from().equals("LIB")) {
          daysOut = transaction.days();
        } else {
          daysOut = daysOut + transaction.days();
        }

        if (transaction.to().equals("LIB")) {
          finePayer = transaction.from();
        }
      }


      if (daysOut > DAYS_THRESHOLD && Objects.nonNull(finePayer)) {
        finesByBook.put(entry.getKey(), new Fine(daysOut - DAYS_THRESHOLD, finePayer, entry.getKey()));
      }
    }
    return finesByBook;
  }


}
