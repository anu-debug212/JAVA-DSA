//take 3 positive integer and print the greatest of them(without using logical operator)
import java.util.Scanner;

public class withoutlog {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the first number");
        int a =sc.nextInt();
        System.out.println("enter the second number");
        int b= sc.nextInt();
        System.out.println("enter the third number");
        int c =sc.nextInt();
        if (a>=b){
            if (a>=c){
                System.out.println(a  + "is greater");

            }
            else{
                System.out.println(c + "is greater");
            }
        }else{
            if (b>=c){
                System.out.println( b + "is greater");

            }
            else{
                System.out.println(c + "is greater");
            }
        }
    }
}
