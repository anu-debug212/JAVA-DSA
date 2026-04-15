//WAP in java to calculate the sum  of natural numbers up to
//a given positive integer n.
import java.util.Scanner;

public class SumOfNaturalNumbers {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter a positive integer n:");
        int n =sc.nextInt();
        //check if the input is positive or not
        if (n<=0){
            System.out.println("please enter a positive integer");

        }else{
            int sum =0;
            //calculate the sum of natural number
            for( int i =1;i<=n; i++){
                sum +=i;

            }
            System.out.println("the sum of natural number up to" +n+ "is:" +sum);
        }
    }


}
