//WAp to print multiplication table for a given number n.
import java.util.Scanner;

public class multiplicationTable {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        //Ask the user for the number n.
        System.out.println("enter a number n:");
        int n =sc.nextInt();
        //loop for the multiplication table for n
        System.out.println("multiplication table for " +n+ ":");
        for(int i =1;i <=10;i++){
            System.out.println(n+"x"+i+"=" +(n*i));

        }
    }
}
