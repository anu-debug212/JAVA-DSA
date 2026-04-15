package Arrays;
import java.util.Scanner;


public class transposeMatrix {
    static void print(int[][] arr) {
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.println(arr[i][j]+"");
            }
            System.out.println();
        }
    }
    static int[][] findTranspose(int[][] matrix, int r, int c){
        int[][] ans=new int[c][r];
        for (int i = 0; i < c; i++) {
            for (int j = 0; j < r; j++) {
                ans[i][j]=matrix[j][i];
                
            }

        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number of rows and columns");
        int r=sc.nextInt();
        int c =sc.nextInt();
        int [][] matrix=new int[r][c];
        int totalelement =r*c;


    }
}
