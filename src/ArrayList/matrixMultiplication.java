package ArrayList;

import java.util.Scanner;

public class matrixMultiplication {

        // Method to print a matrix
        static void print(int[][] arr) {
            for(int i=0;i<arr.length;i++){
                for(int j=0;j<arr[i].length;j++){
                    System.out.println(arr[i][j]+"");
                }
                System.out.println();
            }
        }

        // Method to multiply two matrices
        static void multiply(int[][] a, int r1, int c1, int[][] b, int r2, int c2) {
            // Check if multiplication is possible
            if (c1 != r2) {
                System.out.println("Matrix multiplication not possible: Column of Matrix 1 != Row of Matrix 2");
                return;
            }

            int[][] mul = new int[r1][c2];

            // Matrix multiplication logic
            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c2; j++) {
                    for (int k = 0; k < c1; k++) {  // Fixed loop bound here
                        mul[i][j] += a[i][k] * b[k][j];
                    }
                }
            }

            System.out.println("Multiplication of two matrices is:");
            print(mul);
        }

        // Main method to run the program
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Input for Matrix 1
            System.out.println("Enter the number of rows for Matrix 1:");
            int r1 = sc.nextInt();

            System.out.println("Enter the number of columns for Matrix 1:");
            int c1 = sc.nextInt();

            int[][] a = new int[r1][c1];
            System.out.println("Enter values for Matrix 1:");
            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c1; j++) {
                    a[i][j] = sc.nextInt();
                }
            }

            // Input for Matrix 2
            System.out.println("Enter the number of rows for Matrix 2:");
            int r2 = sc.nextInt();

            System.out.println("Enter the number of columns for Matrix 2:");
            int c2 = sc.nextInt();

            int[][] b = new int[r2][c2];
            System.out.println("Enter values for Matrix 2:");
            for (int i = 0; i < r2; i++) {
                for (int j = 0; j < c2; j++) {
                    b[i][j] = sc.nextInt();
                }
            }

            // Display matrices
            System.out.println("Matrix 1:");
            print(a);

            System.out.println("Matrix 2:");
            print(b);

            // Multiply matrices
            multiply(a, r1, c1, b, r2, c2);
        }
    }


