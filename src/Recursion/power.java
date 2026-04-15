package Recursion;
import java.util.Scanner;
public class power {
    public static int pow(int a,int b){
        if(a==0&& b==0){ System.out.println("not define");
        return -1;}
        if(b==0) return 1;
        return a * pow(a,b-1);

    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter base:");
        int a =sc.nextInt();
        System.out.println("enter power:");
        int b =sc.nextInt();
        System.out.println(pow(a,b));

    }
}
