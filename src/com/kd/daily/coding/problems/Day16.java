package com.kd.daily.coding.problems;

import com.kd.utils.Utils;

/**
 * You run an e-commerce website and want to record the last N order ids in a log.
 * Implement a data structure to accomplish this, with the following API:
 *
 * record(order_id): adds the order_id to the log
 * get_last(i): gets the ith last element from the log. i is guaranteed to be smaller than or equal to N.
 * You should be as efficient with time and space as possible.
 *
 * #twitter #easy
 */
public class Day16 {

  /**
   * [1, 2, 3, 4, 5] , i = 1 (5), i = 2 (4), i = 3 (3)
   * [6, 2, 3, 4, 5] , i = 1 (6), i = 2 (5)
   * [6, 7, 3, 4, 5]
   * [6, 7, 8, 4, 5]
   * [6, 7, 8, 9, 5]
   * [6, 7, 8, 9, 10]
   *
   *
   * @param args
   */

  private static int[] log = new int[5];
  private static int pos = -1;

  public static void main(String[] args) {

    record(1);
    record(2);
    record(3);
    record(4);
    record(5);
    record(6);
    record(7);
    record(8);
    record(9);

    Utils.printArray(log);

    System.out.println(getLast(1));
    System.out.println(getLast(2));
    System.out.println(getLast(3));
    System.out.println(getLast(4));
    System.out.println(getLast(5));
  }

  private static void record(int orderId) {
    pos++;
    pos = pos % log.length;
    log[pos] = orderId;
  }

  private static int getLast(int i) {
    int index = (pos + log.length) - (i - 1);
    index = index % log.length;
    return log[index];
  }


}
