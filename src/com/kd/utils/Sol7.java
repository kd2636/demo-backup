package com.kd.utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class Sol7 {
  public static class Employee {
    Integer salary;
    String name;
    Employee(String name, Integer salary) {
      this.name = name;
      this.salary = salary;
    }
    public String toString() {
      return this.name + "  - " + this.salary;
    }
  }
  public static void main(String[] args) {
    List<Employee> employees = new ArrayList<>();
    employees.add(new Employee("vivek", 100));
    employees.add(new Employee("Rinku", 400));
    employees.add(new Employee("Vishal", 600));
    employees.add(new Employee("shankar", 500));
    employees.add(new Employee("shyam", 500));
    employees.add(new Employee("tinku", 300));
    int n = 2;


//    Set<Integer> uniqueSalaries = employees.stream().map(employee -> employee.salary).collect(Collectors.toSet());
//    List<Integer> salaries = new ArrayList<>(uniqueSalaries);
//    Collections.sort(salaries, (a, b) -> b - a);
//    Map<Integer, List<Employee>> salaryEmployeeMap = employees.stream().collect(Collectors.groupingBy(employee -> employee.salary));
//    System.out.println(salaryEmployeeMap.get(salaries.get(n - 1)));


    Integer nSalary = employees
        .stream()
        .map(e -> e.salary)
        .distinct()
        .sorted((a, b) -> b - a)
        .skip(n - 1)
        .findFirst()
        .orElse(null);

    List<Employee> ans = employees
        .stream()
        .filter(e -> e.salary.equals(nSalary))
        .collect(Collectors.toList());

    System.out.println(ans);

  }
}
