/*
 * Chapter 3
 * Section 3.8 - 3.16
 * Exercise 3.20
 * (Science: wind-chill temperature) Programming Exercise 2.17 gives a formula to 
 * compute the wind-chill temperature. The formula is valid for temperatures in the 
 * range between -58°F and 41°F and wind speed greater than or equal to 2. Write 
 * a program that prompts the user to enter a temperature and a wind speed. The 
 * program displays the wind-chill temperature if the input is valid; otherwise, it dis
 * plays a message indicating whether the temperature and/or wind speed is invalid.
 */
package chapter03;

import java.util.Scanner;

/*
 * twc = 35.74 + 0.6215 * ta - 35.75 * v^0.16 + 0.4275 * ta * v^0.16
 *
 * where 'ta' is the outside temperature measured in degrees Fahrenheit, 'v' is the speed 
 * measured in miles per hour, and 'twc' is the wind-chill temperature. The formula cannot 
 * be used for wind speeds below 2 mph or temperatures below -58°F or above 41°F.
*/

/**
 *
 * @author emaph
 */
public class Exercise03_20 {
  
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    // prompts the user to enter a temperature between -58°F and 41°F and a
    // wind speed greater than or equal to 2
    System.out.print("Enter the temperature in Fahrenheit between -58°F and 41°F: ");
    double ta = input.nextDouble();
    if (ta < -58 || ta > 41) {
      System.out.println("Temperature must be between -58°F and 41°F");
      System.exit(1);
    }
    
    System.out.print("Enter the wind speed (>= 2) in miles per hour: ");
    double v = input.nextDouble();
    if (v < 2) {
      System.out.println("Speed must be greater than or equal to 2");
      System.exit(1);
    }
    
    // Calculate wind-chill index
    double twc = 35.74 + 0.6215 * ta - 35.75 * Math.pow(v, 0.16) + 0.4275 * ta * Math.pow(v, 0.16);
    
    // Display the results
    System.out.println("The wind chill index is " + twc);   
  }
}

/*
Enter the temperature in Fahrenheit between -58�F and 41�F: 5.3
  Enter the wind speed (>= 2) in miles per hour: 6
  The wind chill index is -5.567068455881625

  Enter the temperature in Fahrenheit between -58�F and 41�F: 20
  Enter the wind speed (>= 2) in miles per hour: 4
  The wind chill index is 14.21540906987616

  Enter the temperature in Fahrenheit between -58�F and 41�F: -60
  Temperature must be between -58�F and 41�F

  Enter the temperature in Fahrenheit between -58�F and 41�F: 5
  Enter the wind speed (>= 2) in miles per hour: 1
  Speed must be greater than or equal to 2
*/
