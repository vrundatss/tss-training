package com.tss.test;

import java.util.Scanner;

public class SecondMaximum {
    static Scanner scanner = new Scanner(System.in);

        public static void main(String args[]){
//            int[] arr = {10 , 15, 4, 20 ,18};
            System.out.print("Enter Size of an Array : ");

            int size = scanner.nextInt();

            int[] array = new int[size];

            System.out.println("Enter Array elements : ");

            for(int i =0; i < size ; i++){
                array[i] = scanner.nextInt();
            }

            int first = Integer.MIN_VALUE;
            int second =  Integer.MIN_VALUE;

            for(int i = 0; i < array.length; i++){
                if(array[i] > first){
                    second = first;
                    first = array[i];
                }
                else if(array[i] > second && array[i] != first){
                    second = array[i];
                }

            }
            System.out.println("Second largest element is : " + second);

        }
    }


