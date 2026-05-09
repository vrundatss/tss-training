package com.tss.practice;

import java.util.Random;
import java.util.Scanner;

public class WordGuessGame {
    static  Scanner scanner = new Scanner(System.in);
    static  Random random = new Random();

    public static void main(String args[]) {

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

        public static void playGame(){

            String[] words = {"app", "tig", "ver", "cha", "use", "one", "ant", "tab"};

            String randomWord = words[random.nextInt(words.length)];

            char[] hiddenWord = new char[randomWord.length()];
            for (int i = 0; i < randomWord.length(); i++) {
                hiddenWord[i] = '_';
            }

            int tries = 0;
            while (tries < 5){
                String input = "";
                while (true) {
                    System.out.print("\nEnter a letter: ");
                    input = scanner.nextLine().trim(); // use nextLine() to safely capture input
                    if (input.length() == 1 && Character.isLetter(input.charAt(0))) {
                        break;
                    }
                    System.out.println("Please enter a single valid letter (a-z).");
                }
                char guess = Character.toLowerCase(input.charAt(0));
                tries++;
                if(tries == 5){
                    System.out.println("Better luck next time...");
                    System.out.println("Random Word is : " + randomWord);
                    return;
                }

                boolean correct = false;
                for(int i = 0; i < randomWord.length(); i++){
                    if(randomWord.charAt(i) == guess){
                        hiddenWord[i] = guess;
                        correct = true;
                    }

                }
                if(!correct){
                    System.out.println("Wrong guess...");
                }
                else {
                    System.out.println("Good guess...");

                }

                if(isWordGuessed(hiddenWord)){
                    System.out.println("You guessed the word: " + randomWord);
                    return;
                }

            }
            System.out.println("\nOut of attempts! The word was: " + randomWord);

        }
    private static boolean isWordGuessed(char[] hiddenWord) {
        for (char c : hiddenWord) {
            if (c == '_') {
                return false;
            }
        }
        return true;
    }



}
