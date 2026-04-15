package SelectionSort;
import java.util.*;
public class selectionsorting {
    static void selectionSort(int[] arr){
        int n=arr.length;
        for (int i = 0; i < n-1; i++) {// i represent the current index
            int min_index=i;
            for (int j = i+1; j < n; j++) {
                if(arr[j]<arr[min_index]){
                    min_index=j;
                }

            }
            //swapping of eleemnts
            int temp=arr[i];
            arr[i]=arr[min_index];
            arr[min_index]=temp;

        }

    }
    public static void main(String[] args) {
      int [] arr= {8,9,4,2,7};
        selectionSort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] +" ");

        }
    }
}
