import java.util.Scanner;
public class costpricesellingprice {
    public static void main(String[] args) {
        Scanner Sc= new Scanner(System.in);
        System.out.println("enter the cost price:");
        int cp=Sc.nextInt();
        System.out.println("enter the selling price:");
        int sp=Sc.nextInt();
        if(sp>cp){
            System.out.println("profit" + (sp-cp));
        }
        else if(sp<cp){
            System.out.println("loss" +  (cp-sp));
        }
        else{
            System.out.println("no profit no loss");
        }
    }

}
