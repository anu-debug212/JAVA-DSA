// take positive integer input and tell if it is a 5digit number or not
import java.util.Scanner;

public class fivedigit {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the number:");
        int n = sc.nextInt();
        if (n>9999 && n<99999){
            System.out.println("this is a five digit number");
        }else{
            System.out.println("not a five digit number");
        }

    }
}
