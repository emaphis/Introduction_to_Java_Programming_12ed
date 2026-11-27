/*
 * Chapter 3
 * Section 3.8 - 3.16
 * Exercise 3.17
 * (Game: scissor, rock, paper) Write a program that plays the popular scissor
 * rock–paper game. (A scissor can cut a paper, a rock can knock a scissor, and
 * a paper can wrap a rock.) The program randomly generates a number 0, 1, or
 * 2 representing scissor, rock, and paper. The program prompts the user to enter
 * a number 0, 1, or 2 and displays a message indicating whether the user or the
 * computer wins, loses, or draws.
 */
package chapter03;

import java.util.Scanner;

/**
 * A program that plays the popular scissor rock–paper game. (A scissor can cut
 * a paper, a rock can knock a scissor, and a paper can wrap a rock.)
 *
 * @author emaph
 */
public class Exercise03_17 {

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("scissor (0), rock (1), paper (2): ");
    int playerPick = input.nextInt();

    String playerLabel;
    switch (playerPick) {
      case 0:
        playerLabel = "scissors";
        break;
      case 1:
        playerLabel = "rock";
        break;
      case 2:
        playerLabel = "paper";
        break;
      default:
        playerLabel = "unkown";
    }


    int computerPick = (int) (Math.random() * 3);

    String computerLabel;
    switch (computerPick) {
      case 0:
        computerLabel = "scissors";
        break;
      case 1:
        computerLabel = "rock";
        break;
      case 2:
        computerLabel = "paper";
        break;
      default:
        computerLabel = "unkown";
    }

    // Scissors 0 > Rock 1 > Paper 2 > Scisors 0

    String output = "...";
    if (playerPick == computerPick)
      output = " too. It is a draw.";
    else {
      switch (playerPick) {
        case 0:  // Scissors
          if (computerPick == 1)
            output = ". You lost.";
          else if (computerPick == 2)
            output = ". You won.";
          break;
        case 1:  // Rock
          if (computerPick == 2)
            output = ". You lost.";
          else if (computerPick == 0)
            output = ". You won";
          break;
        case 2:  // Paper
          if (computerPick == 0)
            output = ". You lost.";
          else if (computerPick == 1)
            output = ". You won.";
          break;
        default:
          output = ". This game can't happen";
      }

    }
     System.out.println("The computer is " + computerLabel + ". You are " + playerLabel + output);
  }
}

/*
  scissor (0), rock (1), paper (2): 2
  The computer is paper. You are paper too. It is a draw.

  scissor (0), rock (1), paper (2): 0
  The computer is paper. You are scissors. You won.

  scissor (0), rock (1), paper (2): 1
  The computer is paper. You are rock. You lost.
*/
