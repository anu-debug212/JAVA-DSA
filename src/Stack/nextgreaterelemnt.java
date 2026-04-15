package Stack;
import java.util.*;
public class nextgreaterelemnt {
    public static void main(String[] args) {
        int []arr={1,3,2,1,8,6,3,4};
        int[] resultant=new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            int ele=arr[i];
            resultant[i]=-1;
            for (int j = i+1; j <arr.length ; j++) {
                if(arr[j]>arr[i]){
                    resultant[i]=arr[j];
                    break;
                }
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + " ");
            
        }
        System.out.println();
        for (int i = 0; i < resultant.length; i++) {
            System.out.println(resultant[i]+" ");

        }

    }
}
