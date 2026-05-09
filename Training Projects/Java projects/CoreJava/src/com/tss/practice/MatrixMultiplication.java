package com.tss.practice;

import java.util.Scanner;

public class MatrixMultiplication {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.print("Enter rows and columns for first matrix: ");
        int r1 = scanner.nextInt();
        int c1 = scanner.nextInt();

        System.out.print("Enter rows and columns for second matrix: ");
        int r2 = scanner.nextInt();
        int c2 = scanner.nextInt();

        if (c1 != r2) {
            System.out.println("Matrix multiplication not possible. (Columns of first matrix != Rows of second matrix)");
            return;
        }

        int[][] matrix1 = new int[r1][c1];
        int[][] matrix2 = new int[r2][c2];
        int[][] resultMatrix = new int[r1][c2];

        System.out.println("Enter the elements of Matrix 1: ");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                matrix1[i][j] = scanner.nextInt();
            }
        }

        System.out.println("Enter the elements of Matrix 2: ");
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                matrix2[i][j] = scanner.nextInt();
            }
        }

        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                resultMatrix[i][j] = multiply(matrix1, matrix2, i, j, 0, c1);
            }
        }

        System.out.println("Resultant Matrix:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                System.out.print(resultMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    private static int multiply(int[][] matrix1, int[][] matrix2, int i, int j, int k, int c1) {
        if (k == c1) {
            return 0;
        }
        return matrix1[i][k] * matrix2[k][j] + multiply(matrix1, matrix2, i, j, k + 1, c1);
    }
}
