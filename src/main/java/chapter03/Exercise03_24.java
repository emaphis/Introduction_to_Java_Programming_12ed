/*
 * Chapter 3
 * Section 3.8 - 3.16
 * Exercise 3.24
 * (Game: pick a card) Write a program that simulates picking a card from a deck
 * of 52 cards. Your program should display the rank (Ace, 2, 3, 4, 5, 6, 7, 8, 9, 10,
 * Jack, Queen, King) and suit (Clubs, Diamonds, Hearts, Spades) of the card.
 */
package chapter03;

/**
 * Program displays the rank (Ace, 2, 3, 4, 5, 6, 7, 8, 9, 10, Jack, Queen,
 * King) and suit (Clubs, Diamonds, Hearts, Spades) of the card.
 *
 * @author emaph
 */
public class Exercise03_24 {

  public static void main(String[] args) {
    final int pickCard = (int)(Math.random() * 52);

    String rank;
    switch (pickCard % 13) {
      case 0:
        rank = "Ace";
        break;
      case 10:
        rank = "Jack";
        break;
      case 11:
        rank = "Queen";
        break;
      case 12:
        rank = "King";
        break;
      default:
        rank = Integer.toString(pickCard % 13 + 1);
        break;
    }

    String suit = "";
    switch (pickCard / 13) {
      case 0:
        suit = "Clubs";
        break;
      case 1:
        suit = "Diamonds";
        break;
      case 2:
        suit = "Hearts";
        break;
      case 3:
        suit = "Spades";
        break;
      default:
        break;
    }

    System.out.println("The card you picked is " + rank + " of " + suit);
  }
}

/*
  The card you picked is Queen of Diamonds

  The card you picked is 10 of Hearts

  The card you picked is 4 of Diamonds

  The card you picked is 6 of Clubs
*/
