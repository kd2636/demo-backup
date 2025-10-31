package com.kd.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

public class Sol9 {

  private static class Employee {
    String dept;
    int salary;

    Employee(String dept, int salary) {
      this.dept = dept;
      this.salary = salary;
    }

    public String toString() {
      return dept + " - " + salary;
    }
  }

  public static void main(String[] args) {
    System.out.println("trying if return");
    if (true) {
      System.out.println("before break");
      System.out.println("after break");
    }
    System.out.println("outside if");
    List<String> words = Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple");
    StringBuilder concatenated = words.stream().map(s -> new StringBuilder(s)).reduce(new StringBuilder(""), (res, word) -> {
      res.append(word);
      res.append(",");
      return res;
    });
    concatenated.setLength(concatenated.length() - 1);
    System.out.println(concatenated.toString());

    func();
    salary();
    sort();

    String r  = words.stream().collect(Collectors.joining(","));

    ExecutorService executor = Executors.newFixedThreadPool(1);

    // Define a Callable task that will throw a RuntimeException
    Callable<String> problematicTask = () -> {
      System.out.println("Problematic task is running...");
      // Simulate some work before throwing the exception
      Thread.sleep(4000);
      throw new Exception("An intentional error occurred in the task.");
    };

    // Submit the task and get the Future object
    Future<String> future = executor.submit(problematicTask);
    // The calling thread can continue doing other things.
    System.out.println("Main thread is doing other work...");

    try {
      // This call to get() will block until the task is complete.
      // When the task finishes with an exception, get() throws ExecutionException.
      String result = future.get();
      System.out.println("Task finished with result: " + result);
    } catch (ExecutionException | InterruptedException e) {
      // The original exception is wrapped inside an ExecutionException.
      System.err.println("Caught ExecutionException while getting result.");
      // Use getCause() to retrieve the original cause
      Throwable originalCause = e.getCause();
      System.err.println("Original exception was: " + originalCause.getClass().getName());
      System.err.println("Original exception message: " + originalCause.getMessage());
    } finally {
      // Always shut down the executor
      executor.shutdown();
      System.out.println("Executor has been shut down.");
    }
  }

  public static void func() {
    String input = "programming";
    Map<Character, Long> map = input.chars()
        .mapToObj(i -> (char)i)
        .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

    Set<Long> topFrequencies = map.entrySet().stream()
        .map(entry -> entry.getValue())
        .sorted(Comparator.reverseOrder())
        .limit(3)
        .collect(Collectors.toSet());

    System.out.println("tf - " + topFrequencies);

    List<Character> topWords = map.entrySet().stream()
        .filter(entry -> topFrequencies.contains(entry.getValue()))
        .limit(3)
        .map(entry -> entry.getKey())
        .collect(Collectors.toList());

    System.out.println("tw - " + topWords);

  }

  private static void salary() {
    List<Employee> employees = new ArrayList<>();
    employees.add(new Employee("it", 100));
    employees.add(new Employee("accounts", 100));
    employees.add(new Employee("it", 200));
    employees.add(new Employee("it", 100));
    employees.add(new Employee("accounts", 50));
    employees.add(new Employee("accounts", 100));
    employees.add(new Employee("accounts", 101));
    employees.add(new Employee("it", 210));
    employees.add(new Employee("it", 210));

    Map<String, Integer> map = employees.stream()
        .collect(Collectors.toMap(
            employee -> employee.dept,
            employee -> employee.salary,
            Math::max
        ));
    System.out.println(map);
  }

  private static void sort() {
    List<Employee> employees = new ArrayList<>();
    employees.add(new Employee("it", 100));
    employees.add(new Employee("accounts", 100));
    employees.add(new Employee("it", 200));
    employees.add(new Employee("it", 100));
    employees.add(new Employee("accounts", 50));
    employees.add(new Employee("accounts", 100));
    employees.add(new Employee("accounts", 101));
    employees.add(new Employee("it", 210));
    employees.add(new Employee("it", 210));

//    Collections.sort(employees, (a, b) -> {
//      if (a.dept.equals(b.dept)) {
//        return b.salary - a.salary;
//      } else {
//        return a.dept.compareTo(b.dept);
//      }
//    });
//    System.out.println(employees);

    employees.stream()
        .sorted((a, b) -> {
          if (a.dept.equals(b.dept)) {
            return b.salary - a.salary;
          } else {
            return a.dept.compareTo(b.dept);
          }
      })
        .forEach(employee -> System.out.println(employee));

    System.out.println(employees);

  }


}
