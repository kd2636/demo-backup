package com.kd.utils;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class COWALD {

  public static void main(String[] args) {
    List<Integer> list = new CopyOnWriteArrayList<>();
    list.add(1);
    list.add(2);
    list.add(3);
    list.add(4);

    Runnable iteratorTask = () -> {
      for (int num : list) {
        sleep(1000);
        System.out.println("iterator : num - " + num);
      }
    };

    Runnable modifierTask = () -> {
      sleep(2100);
      list.set(3, 50);
      System.out.println("modified");
    };

    new Thread(iteratorTask).start();
    new Thread(modifierTask).start();

    sleep(6000);
    new Thread(iteratorTask).start();
  }

  private static void sleep(long millis) {
    try {
      Thread.sleep(millis);
    } catch (InterruptedException e) {
      throw new RuntimeException(e);
    }
  }
}
