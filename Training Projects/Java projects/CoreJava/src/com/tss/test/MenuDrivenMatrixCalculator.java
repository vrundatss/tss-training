package com.tss.test;

import javax.swing.*;
import java.util.Scanner;

import static java.lang.System.exit;

public class MenuDrivenMatrixCalculator {
    static Scanner scanner = new Scanner(System.in);

    static boolean isMatrixCreated = false;
    static int magicSum = 0;

    public static void main(String args[]) {


         int r1 = 0 , r2  =0 , c1 = 0  ,c2 =0 ;
         int[][] matrix1 = new int[r1][c1];
         int[][] matrix2 = new int[r2][c2];

         int choice = 0;
        do {
            System.out.println("\n============ Menu Driven Matrix  ============");
            System.out.println("1. Create Matrix");
            System.out.println("2. Display Matrix");
            System.out.println("3. Addition");
            System.out.println("4. Multiplication");
            System.out.println("5. Check for Magical Matrix");
            System.out.println("6. Check for Prime-Harmonic Matrix");
            System.out.println("7. Exit");

            String input = "";
            System.out.print("Enter your choice : ");

            while(true){
//                scanner.next();
                input = scanner.next();

                if(input.length() == 1 && (input.charAt(0) >= '1' && input.charAt(0) <= '7' )){
                    choice = Integer.parseInt(input);
                    break;
                }
                System.out.print("Enter valid choice (between 1 to 7) : ");
            }

            if (!isMatrixCreated && choice != 1 && choice != 7) {
                System.out.println("Create matrix first....");
                matrix1 = createMatrix(choice);
                matrix2 = createMatrix(choice);
                isMatrixCreated = true;
            }

            switch (choice) {
                case 1:
                    System.out.println("For Matrix A ==> ");
                    matrix1 = createMatrix(choice);
                    System.out.println("For Matrix B ==> ");
                    matrix2 = createMatrix(choice);
                    isMatrixCreated = true;
                    break;

                case 2:
                    System.out.println("Matrix A ==> ");
                    displayMatrix(matrix1);
                    System.out.println("Matrix B ==> ");
                    displayMatrix(matrix2);
                    break;

                case 3:
                    addition(matrix1 , matrix2);
                    break;

                case 4:
                    multiplication(matrix1 , matrix2);
                    break;

                case 5:
                    magicalMatrix(matrix1 , matrix2 , choice);
                    break;

                case 6:
                    primeHarmonicMatrix(matrix1 , matrix2 , choice);
                    break;

                case 7:
                    System.out.println("Exiting...");
                    exit(0);
                    break;

                default:
                    System.out.println("Enter valid choice..."); }


        } while (choice != 7);
    }

    private static int[][] createMatrix(int choice){

        int r1 = 0, c1 = 0;
        while (true){
            System.out.print("Enter rows and columns for matrix: ");
            r1 = scanner.nextInt();
            c1 = scanner.nextInt();

            if (r1 <= 0 || c1 <= 0) {
                System.out.println("Enter positive dimensions!");
                continue;
            }

            if(choice == 5){
                if (r1 != c1) {
                    System.out.println("For Magical Matrix, number of rows and columns must be equal (Square matrix).");
                    continue;
                }  
            } else if (choice == 6) {
                if (c1 < 3) {
                    System.out.println("For Prime-Harmonic Matrix, number of columns must be 3 or more.");
                    continue;
                }
            }
            break;
        }

        int[][] matrix = new int[r1][c1];

        System.out.println("Enter the elements of Matrix : ");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }

        return matrix;
    }

    private static void displayMatrix(int[][] matrix){

            int row = matrix.length;
            int column = matrix[0].length;

            for (int i = 0; i < row; i++) {
                for (int j = 0; j < column; j++) {
                    System.out.print(matrix[i][j] + " ");
                }
                System.out.println();
            }
    }

    private static void addition(int[][] matrix1 ,int[][] matrix2 ){

        int r1 = matrix1.length;
        int c1 = matrix1[0].length;
        int r2 = matrix2.length;
        int c2 = matrix2[0].length;

        int[][] resultMatrix = new int[r1][c2];


        if (r1 != r2 || c1 != c2) {
//            System.out.println("Matrix A : " +r1 + " x " + c1);
//            System.out.println("Matrix B : " +r2 + " x " + c2);

            System.out.println("Matrix addtion not possible. (Rows/Columns of first matrix != Rows/Colums of second matrix)");
            return;
        }else {

            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c2; j++) {
                    resultMatrix[i][j] = matrix1[i][j] + matrix2[i][j];
                }
            }
            System.out.println("Addition of Matrix A and B ==> ");
            displayMatrix(resultMatrix);
        }
    }

    private static void multiplication(int[][] matrix1 ,int[][] matrix2 ){
        int r1 = matrix1.length;
        int c1 = matrix1[0].length;
        int r2 = matrix2.length;
        int c2 = matrix2[0].length;

        if (c1 != r2) {
            System.out.println("Matrix multiplication not possible. (Columns of first matrix != Rows of second matrix)");
            return;
        }
        else{
            int[][] resultMatrix = new int[r1][c2];

            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c2; j++) {
                    for(int k = 0; k < r2; k++){
                        resultMatrix[i][j] += matrix1[i][k] * matrix2[k][j];
                    }
//                    resultMatrix[i][j] = multiply(matrix1, matrix2, i, j, 0, c1);
                }
            }
            System.out.println("Multiplication of Matrix A and B ==> ");
            displayMatrix(resultMatrix);
        }
    }

//    private static int multiply(int[][] matrix1, int[][] matrix2, int i, int j, int k, int c1) {
//        if (k == c1) {
//            return 0;
//        }
//        return matrix1[i][k] * matrix2[k][j] + multiply(matrix1, matrix2, i, j, k + 1, c1);
//    }

    private static void magicalMatrix(int[][] matrix1 ,int[][] matrix2, int choice ){

//        int[][] matrix = createMatrix();
        int[][] matrix = chooseMatrix(matrix1 , matrix2 , choice);
        int row = matrix.length;
        int column = matrix[0].length;

        if (row != column) {
            System.out.println("It is not a Square matrix...");
            return;
        }

        if(isMagical(matrix , row , column )){
            System.out.println("It is a Magical matrix with sum = " + magicSum);
        }else{
            System.out.println("It is Not a Magical matrix");
        }

        }

        private static int[][] chooseMatrix(int[][] matrix1 ,int[][] matrix2, int choice ){
            int[][] matrix = new int[0][];

            String createOrExist = "";
            while (true){
                System.out.print("Enter Y to use existed matrices or enter N to create new Matrix (Y or N) :");
                createOrExist = scanner.next();

                if(createOrExist.equalsIgnoreCase("Y") || createOrExist.equalsIgnoreCase("N")){
                    break;
                }else{
                    System.out.println("Enter Y or N...");
                }
            }

            if(createOrExist.equalsIgnoreCase("Y")){
                System.out.println("Matrix A ==> ");
                displayMatrix(matrix1);
                System.out.println("Matrix B ==> ");
                displayMatrix(matrix2);

                String matrixChoice = "";
                while (true){

                    System.out.print("Which Matrix do you want to check for Magical matrix? (A or B) :");
                    matrixChoice = scanner.next();

                    if(matrixChoice.equalsIgnoreCase("A") || matrixChoice.equalsIgnoreCase("B")){
                        break;
                    }else{
                        System.out.println("Enter A or B...");
                    }
                }

                if(matrixChoice.equalsIgnoreCase("A") )
                {
                    matrix = matrix1;
                }else if (matrixChoice.equalsIgnoreCase("B") ) {
                    matrix = matrix2;
                }
            }else if(createOrExist.equalsIgnoreCase("N")){
                 matrix = createMatrix(choice);
            }

            return matrix;

        }
        private static boolean isMagical(int[][] matrix1 , int row , int column){

            magicSum = 0;

            for (int j = 0; j < row; j++) {
                magicSum += matrix1[0][j];
            }

            int diagonal1= 0 , diagonal2 =0;

            for (int i = 0; i < row; i++) {
                int rowSum = 0 , colSum = 0;
                for (int j = 0; j < column; j++) {
                    rowSum += matrix1[i][j];
                    colSum += matrix1[j][i];
                }
                if(rowSum != magicSum || colSum != magicSum){
                    return false;
                }

                diagonal1 += matrix1[i][i];
                diagonal2 += matrix1[i][row - i - 1];
            }
            if(diagonal1 == magicSum && diagonal2 == magicSum){
                return  true;
            }else{
                return false;
            }


        }

    private static void primeHarmonicMatrix(int[][] matrix1 ,int[][] matrix2 , int choice){

//        int[][] matrix = createMatrix();
        int[][] matrix = chooseMatrix(matrix1 , matrix2 , choice);

        int row = matrix.length;
        int column = matrix[0].length;

        if(column < 3){
            System.out.println("Must have more than 2 Columns...");
//            return;
        }

        int primeCount = 0;
        for (int i = 0; i < row; i++) {
            primeCount = 0;
            for (int j = 0; j < column; j++) {
             if(isPrime(matrix[i][j]))
             {
                 primeCount++;
             }
            }

            if(primeCount != 3){
                System.out.println("It is not a Prime-Harmonic matrix!!!");
                return;
            }
        }

            System.out.println("It is a Prime-Harmonic matrix!!!");
    }

    private static boolean isPrime(int element){
        if(element < 2)
            return false;

        for(int i=2; i <= Math.sqrt(element) ; i++){
            if(element % i == 0)
                return false;
        }
        return  true;
    }
    }




