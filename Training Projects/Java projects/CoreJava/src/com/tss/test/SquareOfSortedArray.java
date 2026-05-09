package com.tss.test;

import java.util.Scanner;

public class SquareOfSortedArray {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String args[]){
        System.out.print("Enter Size of an Array : ");

        int size = scanner.nextInt();

        int[] array = new int[size];

        System.out.println("Enter Array elements : ");

        for(int i =0; i < size ; i++){
            array[i] = scanner.nextInt();
        }

        mergeSort(array , 0  , array.length - 1);

        int[] squared = squareOfElements(array);

        mergeSort(squared , 0  , array.length - 1);

        System.out.println("Enter Array elements : ");

        for(int i =0; i < squared.length ; i++){
            System.out.println( squared[i]+ "  ");
        }

    }

    private static int[] squareOfElements(int[] array ){

        int[] squared = new int[array.length];
        for(int i =0; i < array.length ; i++){

            squared[i] = array[i] * array[i];

        }
        return squared;
    }

    private static void merge(int[] arr , int left , int mid , int right){
        int size1 = mid - left + 1;
        int size2 = right - mid;

        int leftArray[] = new int[size1];
        int rightArray[] = new int[size2];

        for (int i = 0; i < size1; i++)
            leftArray[i] = arr[left + i];
        for (int j = 0; j < size2; j++)
            rightArray[j] = arr[mid + 1 + j];

        int i = 0, j = 0;

        int k = left;
        while (i < size1 && j < size2) {
            if (leftArray[i] <= rightArray[j]) {
                arr[k] = leftArray[i];
                i++;
            }
            else {
                arr[k] = rightArray[j];
                j++;
            }
            k++;
        }

        while (i < size1) {
            arr[k] = leftArray[i];
            i++;
            k++;
        }

        while (j < size2) {
            arr[k] = rightArray[j];
            j++;
            k++;
        }
    }

    private static void mergeSort(int[] arr , int left , int right){

        if(left < right) {

            int mid = left + (right - left) / 2;

            mergeSort(arr , left , mid);
            mergeSort(arr , mid + 1 , right );

            merge(arr , left , mid , right);
        }
    }

}
