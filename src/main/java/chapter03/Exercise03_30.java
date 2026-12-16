/*
 * Chapter 3
 * Section 3.8 - 3.16
 * Exercise 3.30
 * (Current time) Revise Programming Exercise 2.8 to display the hour using a
 * 12-hour clock.
 */
package chapter03;

import chapter02.*;
import java.util.Scanner;

/**
 * Display the hour using a 12-hour clock
 *
 * @author emaph
 */
public class Exercise03_30 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("Enter the time zone offset to GMT: ");
    int offset = input.nextInt();

    // Get the current time in total milliseconds since midnight, Jan 1 1970
    long currentTimeMilliseconds = System.currentTimeMillis();

    // Obtain the total seconds since midnight  Jan 1, 1970
    long totalSeconds = currentTimeMilliseconds / 1000;

    // Compute the current second in the minute in the hour
    long currentSecond = totalSeconds % 60;

    // Obtain the total minutes
    long totalMinutes = totalSeconds / 60;

    // Compute the current minute in the hour
    long currentMinute = totalMinutes % 60;

    // Obtain the total hours
    long totalHours = (totalMinutes / 60) + offset;

    // Compute the current hour
    long currentHour = totalHours % 24;
    String label = currentHour >= 12 ? " PM" : " AM";
    currentHour %= 12;

     // Display results
     System.out.println("Current time is " + currentHour + ":"
      + currentMinute + ":" + currentSecond + label);
  }
}

/*
  Enter the time zone offset to GMT: -5
  Current time is 8:13:17 PM
*/
