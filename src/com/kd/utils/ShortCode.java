package com.kd.utils;

import java.util.Random;

public class ShortCode {


  public static void main(String[] args) {
    String url = "https://example.com/123";
    System.out.println("url - " + url);
    System.out.println("shortCode - " + getShortCode(url));
  }


  private static String getShortCode(String url) {

    Long id = getUniqueId();

    Byte[] binaryRepresentation = getBinaryRepresentation(id);
    StringBuilder shortCode = new StringBuilder();

    for (int i = 0; i < 8; i++) {
      int partInt = getDecimal(binaryRepresentation, i, i + 8);
      shortCode.append((char)partInt);
    }

    return shortCode.toString();
  }

  private static Integer getDecimal(Byte[] bytes, int start, int end) {
    int powFactor = 0;
    int sum = 0;
    for (int i = start; i < end; i++) {
      int power = bytes[i] * (int)Math.pow(2, powFactor);
      sum = sum + power;
      powFactor++;
    }
    return sum;
  }

  private static Byte[] getBinaryRepresentation(Long id) {
    Byte[] bytes = new Byte[64];
    int i = 63;

    while (id != 0) {
      long rem = id % 2;
      id = id / 2;
      bytes[i--] = (byte)rem;
    }

    while (i >= 0) {
      bytes[i--] = 0;
    }

    return bytes;
  }

  private static long getUniqueId() {
//    return new Random().nextLong();
    return 1;
  }
}
