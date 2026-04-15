
//if the ages of Ram, Shyam,and Ajay are input through the keyboard WAP to determine the youngest of them

import java.util.Scanner;

public class age {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the age of Ram ");
        int ramAge =sc.nextInt();
        System.out.println("enter the age of shyam");
        int shyamAge=sc.nextInt();
        System.out.println("enter the age of Ajay");
        int AjayAge=sc.nextInt();
        if(ramAge<shyamAge){
            if(ramAge<AjayAge){
                System.out.println("Ram is the youngest");
            }else{
                System.out.println("shyam is the youngest");
            }
        }else{
            if (shyamAge < AjayAge){
                System.out.println("shyam is the youngest");
            }else{
                System.out.println("Ajay is the youngest");
            }
        }


    }
}
