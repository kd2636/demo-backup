package com.kd.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class Avg {

  public static void main(String[] args) {
    int[] counts = {542, 542, 542, 542, 542, 68242, 22840, 68476, 542};
    int[] times = {1, 1, 1, 37, 2, 147, 41, 115, 48};

    int sum = 0;
    int countSum = 0;
    for (int i = 0; i < counts.length; i++) {
      sum = sum + (counts[i] * times[i]);
      countSum = countSum + counts[i];
    }
    System.out.println(countSum);
    System.out.println(sum / countSum);
    List<Integer> temp = new ArrayList<>();
    temp.set(1, 1);
    //Collections.binarySearch();

    Map map = new HashMap();
//    map.remove()
  }
}
