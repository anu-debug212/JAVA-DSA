// grade of students according to their marks
import java.util.Scanner;
public class studentgarde {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the marks");
        int n =sc.nextInt();
        if (n>=81){
            System.out.println("very good");

        }else if (n>=61 && n<=80){
            System.out.println("good");
        }else if (n>=41 && n<=60){
            System.out.println("average");
        }else if (n<=40){
            System.out.println("fail");
        }else{
            System.out.println("invalid");
        }
    }
}
