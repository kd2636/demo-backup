package com.kd.utils;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CHMD {
  public static void main(String[] args) {
    Map<String, Integer> map = new HashMap<>();
    map.put("Kushagra", 1);
    map.put("Ananya", 2);
    map.put("Daksh", 3);

    Runnable iteratorTask = () -> {
      Iterator<String> iterator = map.keySet().iterator();
      while (iterator.hasNext()) {
        sleep(1000);
        String key = iterator.next();
        System.out.println("iterating : key - " +  key + ", value - " + map.get(key));
      }
    };

    Runnable modifierTask = () -> {
      sleep(2100);
      map.put("Daksh", 10);
    };

    new Thread(iteratorTask).start();
    new Thread(modifierTask).start();

    System.out.println("end of main");
  }

  private static void sleep(long millis) {
    try {
      Thread.sleep(millis);
    } catch (InterruptedException e) {
      throw new RuntimeException(e);
    }
  }
}
