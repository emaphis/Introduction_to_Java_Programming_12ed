/*
 * Chapter 3
 * Section 3.8 - 3.16
 * Exercise 3.27
 * (Geometry: points in triangle?) Suppose a right triangle is placed in a plane as
 * shown below. The right-angle point is placed at (0, 0), and the other two points
 * are placed at (200, 0) and (0, 100). Write a program that prompts the user to enter
 * a point with x- and y-coordinates and determines whether the point is inside the
 * triangle.
 */
package chapter03;

import java.util.Scanner;

/**
 * Program that prompts the user to enter a point with x- and y-coordinates
 * and determines whether the point is inside the triangle.
 *
 * @author emaph
 */
public class Exercise03_27 {

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("Enter a point's x- and y-coordinates: ");
    double x = input.nextDouble();
    double y = input.nextDouble();

    // slope of exterior side of right triangle
    double ySlope = -0.5 * x + 100;

    if (x >= 0 && y >= 0 && y <= ySlope)
      System.out.println("The point is in the triangle");
    else
      System.out.println("The point is not in the triangle");
  }
}

/*
  Enter a point's x- and y-coordinates: 100.5 25.5
  The point is in the triangle

  Enter a point's x- and y-coordinates: 100.5 50.5
  The point is not in the triangle

  Enter a point's x- and y-coordinates: 100 200
  The point is not in the triangle
*/
