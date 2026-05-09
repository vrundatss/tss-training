package com.tss.test;

import java.util.Scanner;

public class PeakElement {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String args[]){
        System.out.print("Enter Size of an Array : ");

        int size = scanner.nextInt();

        int[] array = new int[size];

        System.out.println("Enter Array elements : ");

        for(int i =0; i < size ; i++){
            array[i] = scanner.nextInt();
        }

        System.out.print("Maximum Peak element is : " + findPeakElement(array));

    }

    private static int findPeakElement(int[] array) {
        if (array.length == 0) {
            return 0;
        } else if (array.length == 1) {
            return array[0];
        }

        int peak =0 , maxPeak = 0 ;
        for(int i = 1 ; i < array.length-1 ; i++){

            if(array[i] >= array[i-1] && array[i] >= array[i+1]){
                peak = array[i];
                if(peak > maxPeak){
                    maxPeak = peak;
                }
            }

        }

        return maxPeak;

//        int left = 0;
//        int right = array.length - 1;
//
//        while (left < right) {
//            int mid = left + (right - left) / 2;
//
//            if (array[mid] > array[mid + 1]) {
//                right = mid;
//            } else {
//                left = mid + 1;
//            }
//        }
//
//        return array[left];
    }

}
