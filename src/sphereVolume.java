import java.util.Scanner;
public class sphereVolume {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the radius ");
        double r=sc.nextDouble();
        double a= 4*3.14*r*r*r;
        System.out.println("the volue of the sphere is"+a);
    }
}
