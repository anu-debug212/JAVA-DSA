package bubblesort;
import java.util.Arrays;
public class bubbleSort {
    static void buubleSort(int[] arr){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            boolean flag=false;
            for(int j=0;j<n-i-1;j++){

                //last  i element is already is at sorted position so no need to check them
                if(arr[j]>arr[j+1]){
                    // swap a[j] and a[j+1]
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    flag=true;
                }
                if(!flag) return;

            }
        }
    }
    public static void main(String[] args) {
        int[] arr={7,6,5,3};
        buubleSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}