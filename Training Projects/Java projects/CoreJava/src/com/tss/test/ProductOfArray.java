package com.tss.test;

import java.util.Scanner;

public class ProductOfArray {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String args[]){
        System.out.print("Enter Size of an Array : ");

        int size = scanner.nextInt();

        int[] array = new int[size];

        System.out.println("Enter Array elements : ");

        for(int i =0; i < size ; i++){
            array[i] = scanner.nextInt();
        }

        int[] prod = productOfElements(array);


        System.out.println("Product Array : ");

        for(int i =0; i < size ; i++){
            System.out.println((prod[i]/array[i]) + " ");
//            System.out.println(prod[i] + " ");

        }

    }

    private static int[] productOfElements(int[] array) {
        int[] prod = new int[array.length];

        int prefixProd = 1;
        for (int i=0; i < array.length; i++){

            prefixProd *= array[i];
            prod[i]  = prefixProd;
        }

        int suffixProd = 1;
        for (int i= array.length - 1; i >= 0 ; i--){

            prod[i] *= suffixProd;
            suffixProd  *= array[i];
        }

        return prod;
    }
}
