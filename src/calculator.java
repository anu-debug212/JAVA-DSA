//calculator program by using if else
import java.util. Scanner;


public class calculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value of first operand");
        int a =sc.nextInt();
        System.out.println("enter the operator");
        char op =sc.next().charAt(0);
        System.out.println("enter the value of second operand");
        int b =sc.nextInt();
        if (op == '+'){
            System.out.println((a+b));
        }if (op == '-'){
            System.out.println((a*b));
        }if (op == '*'){
            System.out.println((a*b));
        }if (op=='/'){
            System.out.println((a/b));
        }


    }
}
