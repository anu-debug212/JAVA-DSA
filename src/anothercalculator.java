//calculator by switch statements

import java.util. Scanner;


public class anothercalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of first operand");
        int a = sc.nextInt();
        System.out.println("enter the operator");
        char op = sc.next().charAt(0);
        System.out.println("enter the value of second operand");
        int b = sc.nextInt();
        switch(op){
            case '+':
                System.out.println(a+b);
                break;
            case '-':
                System.out.println(a-b);
                break;
            case '/':
                System.out.println(a/b);
                break;
            case'*':
                System.out.println(a*b);
                break;
            default:
                System.out.println("nothing");
                break;
        }
    }
}

