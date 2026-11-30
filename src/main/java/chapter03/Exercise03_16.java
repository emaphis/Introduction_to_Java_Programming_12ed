/*
 * Chapter 3
 * Section 3.8 - 3.16
 * Exercise 3.16
 * (Random point) Write a program that displays a random coordinate in a
 * rectangle. The rectangle is centered at (0, 0) with width 100 and height 200.
 */
package chapter03;

/**
 * A  program that displays a random coordinate in a rectangle.
 * Note:  0,0 is the center of a 100,200 rectangle
 *
 * @author emaph
 */
public class Exercise03_16 {

  public static void main(String[] args) {
    // Calculate the point coordinates.
    double x = Math.random() * 100 - 50;
    double y = Math.random() * 200 - 100;

    // Display the point
    System.out.println(x + ", " + y);
  }
}

/*
  -41.62067502595488, -59.85912527398101

  17.42675255307725, 65.05486735077875

  -37.919209893912054, 32.84628329707883
*/