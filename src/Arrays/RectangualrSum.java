
package Arrays;

import java.util.Scanner;

public class RectangualrSum {

    // Calculate row-wise and column-wise prefix sum
    static void findprefixSumMatrix(int[][] matrix) {
        int r = matrix.length;
        int c = matrix[0].length;

        // Row-wise prefix sum
        for (int i = 0; i < r; i++) {
            for (int j = 1; j < c; j++) {
                matrix[i][j] += matrix[i][j - 1];
            }
        }

        // Column-wise prefix sum (after row-wise)
        for (int j = 0; j < c; j++) {
            for (int i = 1; i < r; i++) {  // Fixed: i = 1 not i = 0
                matrix[i][j] += matrix[i - 1][j];
            }
        }
    }

    static int findSum(int[][] matrix, int l1, int r1, int l2, int r2) {
        findprefixSumMatrix(matrix);

        int sum = matrix[l2][r2];
        int up = (l1 > 0) ? matrix[l1 - 1][r2] : 0;
        int left = (r1 > 0) ? matrix[l2][r1 - 1] : 0;
        int leftUp = (l1 > 0 && r1 > 0) ? matrix[l1 - 1][r1 - 1] : 0;

        return sum - up - left + leftUp;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows and columns of the matrix:");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] matrix = new int[r][c];

        System.out.println("Enter " + (r * c) + " values:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter rectangle boundaries l1 r1 l2 r2:");
        int l1 = sc.nextInt();
        int r1 = sc.nextInt();
        int l2 = sc.nextInt();
        int r2 = sc.nextInt();

        System.out.println("Rectangle sum: " + findSum(matrix, l1, r1, l2, r2));
    }
}





