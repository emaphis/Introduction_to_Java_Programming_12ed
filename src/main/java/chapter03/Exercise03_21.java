/*
 * Chapter 3
 * Section 3.8 - 3.16
 * Exercise 3.21
 * (Science: day of the week) Zeller’s congruence is an algorithm developed by
 * Christian Zeller to calculate the day of the week. The formula is
 *
 *    h = (q + 26 * (m + 1) / 10 + k + k/4 + j/4 + 5*j) % 7
 *
 *  where
 *    * h is the day of the week (0: Saturday, 1: Sunday, 2: Monday, 3: Tuesday, 4:
 *      Wednesday, 5: Thursday, and 6: Friday).
 *    * q is the day of the month.
 *    * m is the month (3: March, 4: April, ..., 12: December). January and February
 *      are counted as months 13 and 14 of the previous year.
 *    * j is year/100
 *    * k is the year of the century (i.e. year % 100).
 *
 *  Note all divisions in this exercise perform an integer division. Write a program
 *  that prompts the user to enter a year, month, and day of the month, and displays
 *  the name of the day of the week.
 *
 *  (Hint: January and February are counted as 13 and 14 in the formula, so you need
 *  to convert the user input 1 to 13 and 2 to 14 for the month and change the year to
 *  the previous year. For example, if the user enters 1 for m and 2015 for year, m will
 *  be 13 and year will be 2014 used in the formula.)
 */
package chapter03;

import java.util.Scanner;

/**
 * Program that prompts the user to enter a year, month, and day of the month,
 * and displays the name of the day of the week.
 *
 * @author emaph
 */
public class Exercise03_21 {

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    // Prompts the user to enter a year, month, and day of the month.
    System.out.print("Enter year: (e.g., 2012): ");
    int year = input.nextInt();
    System.out.print("Enter month: 1-12: ");
    int m = input.nextInt();
    System.out.print("Enter the day of the month: 1-31: ");
    int q = input.nextInt();

    int j = year / 100;
    int k = year % 100;  // year of the century

    // if month is January or February increment by one year
    if (m == 1) {
        m = 13;
        year--;
    } else if (m == 2) {
        m = 14;
        year--;
    }

    // Calculate the the day of the week.
    int h = (q + (26 * (m + 1)) / 10 + k + k/4 + j/4 + 5*j) % 7;

    // Find the day name
    String day = "";
    switch (h) {
      case  0: day = "Saturday"; break;
      case  1: day = "Sunday"; break;
      case  2: day = "Monday"; break;
      case  3: day = "Tuesday"; break;
      case  4: day = "Wednesday"; break;
      case  5: day = "Thursday"; break;
      case  6: day = "Friday";
    }

    // Output result
    System.out.println("Day of the week is " + day);
  }
}

/*

*/