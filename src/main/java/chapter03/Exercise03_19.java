/*
 * Chapter 3
 * Section 3.8 - 3.16
 * Exercise 3.19
 * (Compute the perimeter of a triangle) Write a program that reads three edges for 
 * a triangle and computes the perimeter if the input is valid. Otherwise, display 
 * that the input is invalid. The input is valid if the sum of every pair of two edges is 
 * greater than the remaining edge.
 */
package chapter03;

import java.util.Scanner;

/**
 * Compute the perimeter of a triangle given three sides.
 * 
 * @author emaph
 */
public class Exercise03_19 {
  
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    System.out.print("Enter the three sides of a triangle: ");
    double s1 = input.nextDouble();
    double s2 = input.nextDouble();
    double s3 = input.nextDouble();
    
    if (s1 > s2 + s3 || s2 > s1 + s3 || s3 > s1 + s2)
      System.out.println("Invalid Input.");
    else {
      double perimeter = s1 + s2 + s3;
      System.out.println("The perimeter is " + perimeter);
    }
  }
}

/*
  Enter the three sides of a triangle: 3 4 5
  The perimeter is 12.0

  Enter the three sides of a triangle: 5 6 12
  Invalid Input.
*/
