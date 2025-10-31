package com.kd.utils;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Sol8 {

  /**
   * List of string, frequency of each character
   * input: {"welcome","banana","tatacompany"}
   * @param args
   */
  public static void main(String[] args) {
    List<String> strings = Arrays.asList(new String[]{"welcome","banana","tatacompany"});

//    strings
//        .stream()
//        .forEach(string -> {
//          Map<Character, Integer> freqMap = new HashMap<>();
//          for (char c : string.toCharArray()) {
//            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
//          }
//          System.out.println("String - " + string);
//          System.out.println("Frequency map - " + freqMap);
//        });


//    strings.stream()
//        .forEach(string -> {
//          Map<Character, Long> countMap = getCountMap(string);
//          System.out.println(countMap);
//        });

    map();
  }

  private static Map<Character, Long> getCountMap(String string) {
    return Stream.of(string.split(""))
        .map(s -> (Character)s.charAt(0))
        .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
  }

  private static void map() {
    Set<Integer> set = new HashSet<>();
    set.forEach(System.out::println);

    List<String> list = Arrays.asList("kush", "dalmia");
//    Map<String, Map<Character, Integer>> map = list.stream().collect(Collectors.toMap(
//        s -> s,
//        s -> s.chars().mapToObj(i -> (char) i).collect(Collectors.toMap(c -> c, c -> 1, Integer::sum))
//    ));
    Map<String, Map<Character, Integer>> map = list.stream().collect(Collectors.toMap(
        str -> str,
        str -> Arrays.stream(str.split(""))
            .map(s -> s.charAt(0))
            .collect(Collectors.toMap(c -> c, c -> 1, Integer::sum))
    ));
    System.out.println(map);

    String str = "hello";
    Stream<Character> charStream = IntStream.range(0, str.length())
        .mapToObj(str::charAt);


    List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
    int sumOfSquares = numbers.stream()
        .map(n -> n * n)            // Map step: square each number
        .reduce(0, (a, b) -> a + b);
    System.out.println(sumOfSquares);

    int ide = 0;
    int result = ide;
    for (int i = 0; i < numbers.size(); i++) {
      result = result + numbers.get(i);
    }
    System.out.println(result);


    List<String> words = Arrays.asList("apple", "banana", "grapefruit", "kiwi");

    int longest = words.stream().map(s -> s.length()).reduce(0, (a, b) -> Math.max(a, b));

    String longestWord = words.stream().reduce("", (res, s) -> res.length() > s.length() ? res : s);
    System.out.println(longestWord);


    List<String> sentences = Arrays.asList(
        "apple banana apple",
        "banana orange apple",
        "banana apple grape"
    );

    Map<String, Long> m = sentences
        .stream()
        .flatMap(sen -> Arrays.stream(sen.split(" ")))
        .collect(Collectors.groupingBy(s -> s, Collectors.counting()));
    System.out.println(m);
  }


}
