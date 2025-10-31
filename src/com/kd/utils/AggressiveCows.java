package com.kd.utils;

import java.util.Scanner;

public class AggressiveCows {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while (t-- > 0) {
      int n = sc.nextInt();
      int c = sc.nextInt();
      int[] x = new int[n];
      for (int i = 0; i < n; i++) {
        x[i] = sc.nextInt();
      }
      System.out.println("input - ");
      System.out.println("t - " + t);
      System.out.println("n - " + n);
      System.out.println("c - " + c);
      Utils.printArray(x);
    }
  }

}
