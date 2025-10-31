package com.kd.utils;

import java.util.ArrayList;
import java.util.List;

public class Document {
  public static void main(String[] args) {
    List<String> documents = new ArrayList<>();
    documents.add("s1");
    documents.add("s2");
    Employee e = new Employee(1, "kushagra", documents);

    System.out.println(e.getDocuments());

    e.getDocuments().add("s2");

    System.out.println(e.getDocuments());
  }

}
