package com.kd.daily.coding.problems;

import java.util.Random;

/**
 * The area of a circle is defined as πr^2. Estimate π to 3 decimal places using a Monte Carlo method.
 *
 * Hint: The basic equation of a circle is x2 + y2 = r2.
 *
 * #google #medium
 */
public class Day14 {


  public static void main(String[] args) {
    int numSamples = 1_000_000; // Number of random points
    double estimatedPi = estimatePi(numSamples);
    System.out.printf("Estimated value of pi: %.3f%n", estimatedPi);
  }

  /**
   * Solution by ChatGPT.
   *
   * The method simulates random points inside a square of side length 2,
   * with a circle of radius 1 inscribed within the square. The ratio of
   * points that fall inside the circle to the total number of points
   * approximates the ratio of the circle's area to the square's area.
   * This ratio is pi/4, so multiplying it by 4 gives an estimate of pi.
   *
   * @param numSamples The number of random points to generate.
   * @return An estimate of pi.
   */
  private static double estimatePi(int numSamples) {
    int insideCircle = 0;
    Random random = new Random();

    for (int i = 0; i < numSamples; i++) {
      double x = random.nextDouble() * 2 - 1; // Random value between -1 and 1
      double y = random.nextDouble() * 2 - 1; // Random value between -1 and 1

      if ((x * x) + (y * y) <= 1) {
        insideCircle++;
      }
    }
    double res = ((double) insideCircle / numSamples) * 4;
    System.out.println(res);
    return res;
  }


}
