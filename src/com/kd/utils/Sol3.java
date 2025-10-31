package com.kd.utils;

import java.util.Arrays;
import java.util.Stack;

public class Sol3 {

  static class Pair {
    int val;
    int index;

    Pair (int val, int index) {
      this.val = val;
      this.index = index;
    }
  }
  private static void assertResult(int[] input, int[] expected) {

    int[] actual = dailyTemperatures(input);

    if (!Arrays.equals(actual, expected)) {

      System.out.println("❌ Test Failed!");

      System.out.println("Input:    " + Arrays.toString(input));

      System.out.println("Expected: " + Arrays.toString(expected));

      System.out.println("Actual:   " + Arrays.toString(actual));

      System.out.println();

    }

  }

  public static void main(String[] args) {

    // Define test cases with expected outputs

    int[][] inputs = {
        {73,74,75,71,69,72,76,73},           // 1
        {30,40,50,60},                       // 2
        {30,60,90},                          // 3
        {100},                               // 4 - single element
        {50,50,50,50},                       // 5 - all equal
        {90,80,70,60},                       // 6 - strictly decreasing
        {60,70,80,90},                       // 7 - strictly increasing
        {70,60,70,60,70},                    // 8 - alternating highs/lows
        {31,32,31,32,31,32},                 // 9 - alternating small
        {100,90,95,96,97},                   // 10 - peak near end
        {50,60,55,70},                       // 11 - dip then rise
        {80,81,80,82,83},                    // 12 - multiple rises
        {40,41,42,41,40,43},                 // 13 - dip then jump
        {30,30,31},                          // 14 - equal then rise
        {31,30,30},                          // 15 - drop then flat
        {99,100,99,98,97,96},                // 16 - peak then drop
        {35,36,35,36,35,36,37},              // 17 - alternating then final rise
        {50,49,48,70},                       // 18 - sharp rise after fall
        {40,50,40,30,20},                    // 19 - rise then steady fall
        {60,61,62,50,51,52},                 // 20 - two increasing segments
        {90,85,80,75,85},                    // 21 - fall then one rise
        {60,60,61,61,60,62},                 // 22 - plateaus with rises
        {30,31,32,33,34,35},                 // 23 - long increasing
        {100,99,98,97,96,95},                // 24 - long decreasing
        {45,50,55,45,50,55,60},              // 25 - stepwise rise
        {32,34,36,38,40,39,41},              // 26 - dip in middle
        {70,71,70,71,70,71},                 // 27 - oscillations
        {80,81,82,83,82,81,80},              // 28 - peak then decline
        {30,40,30,40,30,50},                 // 29 - multiple rises
        {100,100,100,99,98}                  // 30 - plateau then fall
    };

    int[][] expectedOutputs = {
        {1,1,4,2,1,1,0,0},                   // 1
        {1,1,1,0},                           // 2
        {1,1,0},                             // 3
        {0},                                 // 4
        {0,0,0,0},                           // 5
        {0,0,0,0},                           // 6
        {1,1,1,0},                           // 7
        {2,1,2,1,0},                         // 8
        {1,0,1,0,1,0},                       // 9
        {0,1,1,1,0},                         // 10
        {1,2,1,0},                           // 11
        {1,2,1,1,0},                         // 12
        {1,1,3,2,1,0},                       // 13
        {2,1,0},                             // 14
        {0,0,0},                             // 15
        {1,0,0,0,0,0},                       // 16
        {1,2,1,2,1,0,0},                     // 17
        {3,2,1,0},                           // 18
        {1,0,2,1,0},                         // 19
        {1,1,3,1,1,0},                       // 20
        {4,3,2,1,0},                         // 21
        {2,1,3,2,1,0},                       // 22
        {1,1,1,1,1,0},                       // 23
        {0,0,0,0,0,0},                       // 24
        {1,1,4,1,1,1,0},                     // 25
        {1,1,1,2,1,1,0},                     // 26
        {1,2,1,2,1,0},                       // 27
        {1,1,1,0,0,0,0},                     // 28
        {1,2,1,3,1,0},                       // 29
        {0,0,0,0,0}                          // 30
    };


    for (int i = 0; i < inputs.length; i++) {

      assertResult(inputs[i], expectedOutputs[i]);

    }
  }



  private static int[] dailyTemperatures(int[] temp) {
    int[] ans = new int[temp.length];
    Stack<Pair> stack = new Stack<>();

    for (int i = 0; i < temp.length; i++) {
      while (!stack.isEmpty() && stack.peek().val <= temp[i]) {
        Pair pair = stack.pop();
        ans[pair.index] = i - pair.index;
      }
      stack.add(new Pair(temp[i], i));
    }
    return ans;
  }
}
