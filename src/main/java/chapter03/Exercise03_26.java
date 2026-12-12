/*
 * Chapter 3
 * Section 3.8 - 3.16
 * Exercise 3.26
 * (Use the &&, ||, and ^ operators) Write a program that prompts the user to
 * enter an integer and determines whether it is divisible by 5 and 6, whether it is
 * divisible by 5 or 6, and whether it is divisible by 5 or 6, but not both.
 */
package chapter03;

import java.util.Scanner;

/**
 * Program that prompts the user to enter an integer and determines
 * whether it is divisible by 5 and 6, whether it is divisible by 5 or 6,
 * and whether it is divisible by 5 or 6, but not both.
 *
 * @author emaph
 */
public class Exercise03_26 {

  public static void main(String[] args) {
    Scanner input = new Scanner(System. in);

    System.out.print("Enter an integer: ");
    int number = input.nextInt();

    boolean fiveAndSix = number % 5 == 0 && number % 6 == 0;
    boolean fiveOrSix = number % 5 == 0 || number % 6 == 0;
    boolean butNotBoth = number % 5 == 0 ^ number % 6 == 0;

    System.out.println("Is " + number + " divisible by 5 and 6? " + fiveAndSix);
    System.out.println("Is " + number + " divisible by 5 or 6? " + fiveOrSix);
    System.out.println("Is " + number + " divisible by 5 or 6 but not both? " + butNotBoth);
  }
}

/*
Enter an integer: 10
Is 10 divisible by 5 and 6? false
Is 10 divisible by 5 or 6? true
Is 10 divisible by 5 or 6 but not both? true

Enter an integer: 12
Is 12 divisible by 5 and 6? false
Is 12 divisible by 5 or 6? true
Is 12 divisible by 5 or 6 but not both? true

Enter an integer: 30
Is 30 divisible by 5 and 6? true
Is 30 divisible by 5 or 6? true
Is 30 divisible by 5 or 6 but not both? false
*/
