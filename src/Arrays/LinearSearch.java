package Arrays;

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
       int [] arr ={12,13,14,15,16,17,18};
       int x=15;
       boolean flag= false;
        for (int i = 0; i <arr.length ; i++) {
            if(arr[i] == x){
                flag=true;
                break;
            }
        }
        if(flag==false)
            System.out.println(" nii mila");
        else System.out.println("mil gya");
        }
}
