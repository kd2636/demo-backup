//package com.kd.daily.coding.problems;
//
//import java.util.function.BiFunction;
//
///**
// * cons(a, b) constructs a pair, and car(pair) and cdr(pair) returns the first and last element of that pair. For example, car(cons(3, 4)) returns 3, and cdr(cons(3, 4)) returns 4.
// *
// * Given this implementation of cons:
// *
// * def cons(a, b):
// *     def pair(f):
// *         return f(a, b)
// *     return pair
// * Implement car and cdr.
// *
// * # janeStreet
// */
//public class Day5 {
//
//  public static void main(String[] args) {
//    Day5 day5 = new Day5();
//    day5.pairUtils();
//  }
//
//  private void pairUtils() {
//
//    // Creating a pair using cons
//    BiFunction<BiFunction<Integer, Integer, Integer>, Void, Integer> pair = cons(3, 4);
//
//    // Example of passing a function to the pair
//    int first = pair.apply((x, y) -> x, null); // Extracts the first element
//    int second = pair.apply((x, y) -> y, null); // Extracts the second element
//
//    System.out.println("First element: " + first); // Output: 3
//    System.out.println("Second element: " + second); // Output: 4
//
//  }
//
//
//  public <T, U> BiFunction<BiFunction<T, U, ?>, T, U> cons(T a, U b) {
//    return (f, v) -> f.apply(a, b);
//  }
//}
