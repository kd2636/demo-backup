package com.kd.daily.coding.problems;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Implement a job scheduler which takes in a function f and an integer n, and calls f after n milliseconds.
 *
 * #apple #medium
 */
public class Day10 {

  ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

  public static void main(String[] args) {

    Day10 day10 = new Day10();
    String name = "Kushagra";
    day10.submitJob(() -> System.out.println("Hello from runnable - " + name), 10000);
    System.out.println("com.kd.utils.Main Thread : Job Scheduled");

    // shuts down the scheduler when all the running jobs are finished
    day10.shutdown();
  }

  //Approach 1 : Without using ExecutorService
//  public void submitJob(Runnable r, int n) {
//    Thread thread = new Thread(() -> {
//      try {
//        Thread.sleep(n);
//      } catch (InterruptedException e) {
//        throw new RuntimeException(e);
//      }
//      r.run();
//    });
//    thread.start();
//    System.out.println("com.kd.utils.Main Thread : Job Submitted");
//  }

  // Approach 2 : using ExecutorService
  public void submitJob(Runnable f, int n) {
    scheduler.schedule(f, n, TimeUnit.MILLISECONDS);
  }

  public void shutdown() {
    scheduler.shutdown();
    try {
      if (!scheduler.awaitTermination(1, TimeUnit.SECONDS)) {
        System.out.println("Force shutting scheduler by shutdownNow()");
        scheduler.shutdownNow();
      }
    } catch (InterruptedException e) {
      scheduler.shutdownNow();
    }
  }
}
