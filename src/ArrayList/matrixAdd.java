package ArrayList;

import java.util.Scanner;

public class matrixAdd {
        static void print(int[][] arr) {
            for (int i = 0; i < arr.length; i++) {
                for (int j = 0; j < arr[i].length; j++) {
                    System.out.print(arr[i][j] + " "); // Changed from println to print for better formatting
                }
                System.out.println();
            }
        }

        static void add(int[][] a, int r1, int c1, int[][] b, int r2, int c2) {
            if (r1 != r2 || c1 != c2) {
                System.out.println("wrong matrices");
                return;
            }
            int[][] sum = new int[r1][c1];
            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c1; j++) {
                    sum[i][j] = a[i][j] + b[i][j];
                }
            }

            // Print the sum matrix
            print(sum);
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("enter the number of rows for matrix 1");
            int r1 = sc.nextInt();

            System.out.println("enter the number of columns for matrix 1");
            int c1 = sc.nextInt();

            int[][] a = new int[r1][c1];
            System.out.println("enter matrix values for matrix 1");
            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c1; j++) {
                    a[i][j] = sc.nextInt();
                }
            }

            System.out.println("enter the number of rows for matrix 2");
            int r2 = sc.nextInt();

            System.out.println("enter the number of columns for matrix 2");
            int c2 = sc.nextInt();

            int[][] b = new int[r2][c2];
            System.out.println("enter matrix values for matrix 2");
            for (int i = 0; i < r2; i++) {
                for (int j = 0; j < c2; j++) {
                    b[i][j] = sc.nextInt();
                }
            }

            System.out.println("matrix 1:");
            print(a);

            System.out.println("matrix 2:");
            print(b);

            System.out.println("the sum of the matrices is:");
            add(a, r1, c1, b, r2, c2);
        }
    }
