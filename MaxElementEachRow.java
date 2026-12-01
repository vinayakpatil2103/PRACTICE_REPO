/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.interview_preparation.Array;

/**
 *
 * @author VINAYAK PATIL
 */


import java.util.Scanner;

public class MaxElementEachRow {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        int rows, cols;

        // Input rows and columns
        System.out.print("Enter number of rows: ");
        rows = s.nextInt();

        System.out.print("Enter number of columns: ");
        cols = s.nextInt();

        int[][] matrix = new int[rows][cols];

        // Input matrix elements
        System.out.println("Enter matrix elements:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = s.nextInt();
            }
        }

        // Print matrix
        System.out.println("Matrix is:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // Find maximum element in each row
        System.out.println("Maximum element in each row:");

        for (int i = 0; i < rows; i++) {

            int max = matrix[i][0];

            for (int j = 0; j < cols; j++) {

                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                }
            }

            System.out.println("Row " + (i + 1) + " Max = " + max);
        }

        s.close();
    }
}