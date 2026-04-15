//axis program
import java.util.Scanner;


public class quadrant {
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.println("enter the value of x");
        int x=sc.nextInt();
        System.out.println("enter the value of y");
        int y =sc.nextInt();
        if (x==0 && y==0){
            System.out.println("the point is at the origin");
        }else if (x==0){
            System.out.println("the point is on y-axis");
        }else if (y==0){
            System.out.println("the point is on x-axis");
        }else if (x>0 && y>0){
            System.out.println("the points is in 1st quadrant");
        }else if (x<0 && y>0){
            System.out.println("the points is in 2 nd quadrant");
        }else if (x<0 && y<0){
            System.out.println("the points is in 3rd quadrant");
        }else if (x>0 && y<0){
            System.out.println("the points is in 4th quadrant");
        }
    }
}
