package Recursion;

public class functionCalls {
    public static void mango(){
        System.out.println("hii i am mango");
    }
    public static void banana(){
        System.out.println("hii i am banana");
        mango();
    }
    public static void apple(){
        System.out.println("hii i am in apple");
        banana();
    }
    public static void main(String[] args){
        System.out.println("hii i am in main mathod");
        apple();

    }
}
