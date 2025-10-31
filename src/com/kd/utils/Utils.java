package com.kd.utils;

public class Utils {

  public static <T> void printArray(int[] arr) {
    if (arr == null || arr.length == 0) {
      System.out.print("[]");
      return ;
    }

    System.out.print("[");
    for (int i = 0; i < arr.length - 1; i++) {
      System.out.print(arr[i] + ", ");
    }
    System.out.println(arr[arr.length - 1] + "]");
  }

  public static <T> void printArray(T[] arr) {
    if (arr == null || arr.length == 0) {
      System.out.print("[]");
      return ;
    }

    System.out.print("[");
    for (int i = 0; i < arr.length - 1; i++) {
      System.out.print(arr[i] + ", ");
    }
    System.out.println(arr[arr.length - 1] + "]");
  }
}
