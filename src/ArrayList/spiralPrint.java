package ArrayList;

import java.util.Scanner;

public class spiralPrint {
    static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    static int[][] generateSpriralOrder(int n) {
        int[][] matrix = new int[n][n];
        int topRow = 0, bottomRow = n - 1;
        int leftCol = 0, rightCol = n - 1;

        int current = 1;

        // FIXED condition: use <= instead of <
        while (current <= n * n) {
            // Top row
            for (int j = leftCol; j <= rightCol && current <= n * n; j++) {
                matrix[topRow][j] = current++;
            }
            topRow++;

            // Right column
            for (int i = topRow; i <= bottomRow && current <= n * n; i++) {
                matrix[i][rightCol] = current++;
            }
            rightCol--;

            // Bottom row
            for (int j = rightCol; j >= leftCol && current <= n * n; j--) {
                matrix[bottomRow][j] = current++;
            }
            bottomRow--;

            // Left column
            for (int i = bottomRow; i >= topRow && current <= n * n; i--) {
                matrix[i][leftCol] = current++;
            }
            leftCol++;
        }

        return matrix;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter n");
        int n = sc.nextInt();
        int[][] matrix = generateSpriralOrder(n);
        printMatrix(matrix);
    }
}
