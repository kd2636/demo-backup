package com.kd.practice;

public class MaxProduct2Numbers {
  public static void main(String[] args) {
    //int[] arr = {-1, 0, 2, 3, 5};
    int[] arr = {0, -2, 2, -1};
    //int[] arr = {-1, 0, 2, 3, 5};
    System.out.println(maxProductOfTwoNums(arr));
  }

  private static int maxProductOfTwoNums(int[] arr) {
    int min = Integer.MAX_VALUE;
    int secondMin = Integer.MAX_VALUE;
    int max = Integer.MIN_VALUE;
    int secondMax = Integer.MIN_VALUE;

    for (int num : arr) {
      if (num > max) {
        secondMax = max;
        max = num;
      } else if (num > secondMax) {
        secondMax = num;
      }

      if (num < min) {
        secondMin = min;
        min = num;
      } else if (num < secondMin) {
        secondMin = num;
      }
    }

    return Math.max(min * secondMin, max * secondMax);
  }
}
