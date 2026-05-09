package com.tss.test;

import java.util.Random;
import java.util.Scanner;

public class PIGDiceGame {

    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {
        while (true) {
            playGame();

            String again;
            while (true) {
                System.out.print("Do you want to play again? (Yes/No): ");
                again = scanner.next();

                if (again.equalsIgnoreCase("Yes") || again.equalsIgnoreCase("No")) {
                    break;
                } else {
                    System.out.println("Please enter only 'Yes' or 'No'.");
                }
            }

            if (again.equalsIgnoreCase("No")) {
                System.out.println("Thanks for playing!");
                break;
            }
        }
    }

    private static void playGame() {
        int totalPoints = 0;

        for (int turn = 1; turn <= 5; turn++) {
            System.out.println("----- Turn " + turn + " -----");

            totalPoints = playTurn(totalPoints);

            if (totalPoints >= 20) {
                System.out.println("You reached 20 points and won the game!");
                System.out.println("Total Points: " + totalPoints);
                return;
            }

            if (turn == 5 && totalPoints < 20) {
                System.out.println("Better luck next time... Total Points: " + totalPoints);
            }
        }
    }

    private static int playTurn(int totalPoints) {
        int turnPoints = 0;

        while (true) {
            System.out.print("Roll or hold? (r/h): ");
            String input = scanner.next();

            if (input.length() != 1 || (!input.equalsIgnoreCase("r") && !input.equalsIgnoreCase("h"))) {
                System.out.println("Enter only 'r' or 'h'...");
                continue;
            }

            char choice = input.toLowerCase().charAt(0);

            if (choice == 'r') {
                int die = random.nextInt(6) + 1;
                System.out.println("Die: " + die);

                if (die == 1) {
                    System.out.println("Oops! Rolled a 1 — turn over, no points added.");
                    return totalPoints;
                } else {
                    turnPoints += die;

                    if (totalPoints + turnPoints >= 20) {
                        return totalPoints + turnPoints;
                    }
                }
            } else {
                totalPoints += turnPoints;
                System.out.println("Total Points: " + totalPoints);
                return totalPoints;
            }
        }
    }
}
