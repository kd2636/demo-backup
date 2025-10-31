package com.kd.utils;

import java.net.Inet4Address;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

public class Employee {

  private final Integer id;
  private final String name;
  private final List<String> documents;

  public Employee(Integer id, String name, List<String> documents) {
    this.id = id;
    this.name = name;
    this.documents = new ArrayList<>(documents);
  }

  public Integer getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public List<String> getDocuments() {
    return new ArrayList<>(documents);
  }

  @Override
  public boolean equals(Object o) {
    if (!(o instanceof Employee employee)) {
      return false;
    }
    return Objects.equals(id, employee.id) && Objects.equals(name, employee.name) &&
        Objects.equals(documents, employee.documents);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name, documents);
  }
}
