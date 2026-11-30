/*
 * Chapter 3
 * Section 3.8 - 3.16
 * Exercise 3.18
 * (Cost of shipping) A shipping company uses the following function to calculate 
 * the cost (in dollars) of shipping based on the weight of the package (in pounds).
 *
 *        / 3.5, if 0 < w <= 1
 *  c(w)= | 5.5, if 1 < w <= 3
 *        | 8.5, if 3 < w <= 10
 *        \ 10.5, if 10 < w <= 20
 *
 * Write a program that prompts the user to enter the weight of the package and 
 * displays the shipping cost. If the weight is negative or zero, display a message 
 * “Invalid input.” If the weight is greater than 20, display a message “The package 
 * cannot be shipped.”
 */
package chapter03;

import java.util.Scanner;

/**
 * A program that prompts the user to enter the weight of the package and 
 * displays the shipping cost. If the weight is negative or zero, display a message 
 * “Invalid input.” If the weight is greater than 20, display a message “The package 
 * cannot be shipped.”
 * 
 * @author emaph
 */
public class Exercise03_18 {
  
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    // Prompt the user for weight.
    System.out.print("Enter the weight of the package: ");
    double weight = input.nextDouble();
    
    if (weight <= 0)
      System.out.println("Invalid input.");
    else if (weight <= 1)
      System.out.println("The shipping cost is $3.50");
    else if (weight <= 3)
      System.out.println("The shipping cost is $5.50.");
    else if (weight <= 10)
      System.out.println("The shipping cost is $8.50.");
    else if (weight <= 10)
      System.out.println("The shipping cost is $8.50.");
    else if (weight <= 20)
      System.out.println("The shipping cost is $10.50.");
    else
      System.out.println("The package cannot be shipped.");
  }
}

/*
  Enter the weight of the package: 0
  Invalid input.

  Enter the weight of the package: .75
  The shipping cost is $3.50.

  Enter the weight of the package: 2.0
  The shipping cost is $5.50.

  Enter the weight of the package: 15
  The shipping cost is $10.50.

  Enter the weight of the package: 30
  The package cannot be shipped.
*/
