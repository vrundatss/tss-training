package com.tss.test;

import java.util.Scanner;

public class RotateArray {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String args[]){
        System.out.print("Enter Size of an Array : ");

        int size = scanner.nextInt();

        int[] array = new int[size];

        System.out.println("Enter Array elements : ");

        for(int i =0; i < size ; i++){
            array[i] = scanner.nextInt();
        }

        System.out.print("Enter Position to Rotate : ");

        int position = scanner.nextInt();

        if(position < 0){
            System.out.println("Enter positive position...");
            System.out.print("Enter Position to Rotate : ");

            position = scanner.nextInt();
        }

        if(position > size){
             position = position % size;
        }

        reverse(array , 0 , size - position - 1 );
        reverse(array , size - position , size - 1);
        reverse(array , 0 , size -1);


        System.out.println("Rotated Array : ");

        for(int i =0; i < size ; i++){
            System.out.println(array[i] + " ");
        }

    }

    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}
