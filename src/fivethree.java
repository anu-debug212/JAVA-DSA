//  Take positive integer input and tell if it is divisible by 5 or 3
import java.util.Scanner;
public class fivethree {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the number");
        int n = sc.nextInt();
        if (n % 5 ==0 || n% 3 ==0){
            System.out.println("number is divisible by 3 or 5");

        }else {
            System.out.println("number is not divisible by 3 or 5");
        }
    }
}
