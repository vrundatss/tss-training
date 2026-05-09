package com.tss.test;

import java.util.Scanner;

public class MaximumOfArray {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String args[]) {

        System.out.print("Enter Size of an Array : ");

        int size = scanner.nextInt();

        int[] array = new int[size];

        System.out.println("Enter Array elements : ");

        for(int i =0; i < size ; i++){
            array[i] = scanner.nextInt();
        }

        int max = 0;
        for(int i =0; i < size - 1; i++) {
            if(array[i+1] > array[i]){
                max = array[i+1];
            }
        }

        System.out.println("Maximum element is : " + max);
    }
}
