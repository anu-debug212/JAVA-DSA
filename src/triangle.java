//take 3 number input and tell if they can be sides  of a trianlge
 import java.util.Scanner;

public class triangle {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the first side:");
        int a =sc.nextInt();
        System.out.println("enter the second side");
        int b = sc.nextInt();
        System.out.println("enter the third side");
        int c =sc.nextInt();
        if((a +b)>c && (b+c)>a && (c+a)>b){
            System.out.println("these are sides of a triangle:");
        }else{
            System.out.println("not sides of the triangle");
        }
    }
}
