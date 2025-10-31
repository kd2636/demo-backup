package com.kd.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Sol2 {

  public static void main(String[] args) {
    List<Integer> list = Arrays.asList(new Integer[]{2, 1, 0, 0, 2, 1});
    int countO = 0;
    int count1 = 0;
    int count2 = 0;

    for (Integer n : list) {
      if (n == 0) countO++;
      if (n == 1) count1++;
      if (n == 2) count2++;
    }


    List<Integer> ans = new ArrayList<>();
    for (int i = 0; i < countO; i++) {
      ans.add(0);
    }
    for (int i = 0; i < count1; i++) {
      ans.add(1);
    }
    for (int i = 0; i < countO; i++) {
      ans.add(2);
    }

    System.out.println(ans);
  }
}
