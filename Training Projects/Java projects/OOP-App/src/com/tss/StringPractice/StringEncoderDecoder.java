package com.tss.StringPractice;

import java.util.Scanner;

public class StringEncoderDecoder {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("\nEnter a String to Encode : ");
        String input = scanner.nextLine();

        input = input.toLowerCase();

        String replacedVowels = replaceVowelsToSymbols(input);

        String shifted = shiftConsonantsForward(replacedVowels);

        String encoded = new StringBuilder(shifted).reverse().toString();


        System.out.println("\nEncoded String : " + encoded);


        String reversed = new StringBuilder(encoded).reverse().toString();

        String shiftedBack = shiftConsonantsBackward(reversed);

        String replacedSymbols = replaceSymbolsToVowels(shiftedBack);

        StringBuilder decoded = new StringBuilder(replacedSymbols);

        System.out.println("\nDecoded String : " + decoded.toString());
    }

    private static String replaceVowelsToSymbols(String input) {
        StringBuilder sb = new StringBuilder();
        for (char ch : input.toCharArray()) {
            switch (ch) {
                case 'a':
                    sb.append('@');
                    break;
                case 'e':
                    sb.append('#');
                    break;
                case 'i':
                    sb.append('!');
                    break;
                case 'o':
                    sb.append('*');
                    break;
                case 'u':
                    sb.append('$');
                    break;

                default:
                    sb.append(ch);
                    break;
            }
        }
        return sb.toString();
    }

    private static String shiftConsonantsForward(String input) {

        StringBuilder sb = new StringBuilder();

        for (char ch : input.toCharArray()) {
            if (Character.isLetter(ch) ) {
                char shifted = (char) (ch + 1);

//                if ("aeiou".indexOf(shifted) != -1)
//                    shifted++;

                if(ch == 'z')
                    shifted = 'a';

                sb.append(shifted);
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    private static String replaceSymbolsToVowels(String input) {
        StringBuilder sb = new StringBuilder();
        for (char ch : input.toCharArray()) {
            switch (ch) {
                case '@':
                    sb.append('a');
                    break;
                case '#':
                    sb.append('e');
                    break;
                case '!':
                    sb.append('i');
                    break;
                case '*':
                    sb.append('o');
                    break;
                case '$':
                    sb.append('u');
                    break;

                default:
                    sb.append(ch);
                    break;
            }
        }
        return sb.toString();
    }

    private static String shiftConsonantsBackward(String input) {

        StringBuilder sb = new StringBuilder();

        for (char ch : input.toCharArray()) {
            if (Character.isLetter(ch) ) {
                char shifted = (char) (ch - 1);

                if(ch == 'a')
                    shifted = 'z';

                sb.append(shifted);
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}
