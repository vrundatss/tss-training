package com.tss.test;

import com.tss.practice.SelectionSort;

import java.util.Random;
import java.util.Scanner;

public class NumberGuesserGame {
    static Random random = new Random();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String args[]) {

        while (true) {

            int number = random.nextInt(100);

            game(number);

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
//        if(input < 1 && input > 100){
//            System.out.println("Enter number between 1 to 100...");
//            return;
//        }



        }

        public static void game(int number){
            Scanner scanner = new Scanner(System.in);

            int tries = 0;
            while (tries < 5){
                System.out.print("Enter number : ");
                int input = scanner.nextInt();

                tries++;
                if(tries == 5 && input != number){
                    System.out.println("Better luck next time...");
                    System.out.println("Random number is : " + number);

                }
                else if (input == number) {
                    System.out.println("You won in " + tries+ " tries..." );
                    break;
                }else if(input > number){
                    System.out.println("Sorry, too high...");
                }else if (input < number){
                    System.out.println("Sorry, too low...");
                }

            }
        }
    }

