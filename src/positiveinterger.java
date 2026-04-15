//take integer input and tell if it is a 3digit number or not.
import java.util.Scanner;
public class positiveinterger {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        if (n>99  && n<1000){
            System.out.println("This is a three digit number");
        }else{
            System.out.println("NOt a three digit number");
        }

    }
}
