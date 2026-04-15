package Arrays;

public class ReverseArrays {
    public static void print(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]+"");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] arr={2,3,5,7,9,11,13,17};
        int n =arr.length;
        print(arr);
        int i =0, j=n-1;
        while(i<j){
            int tem=arr[i];
            arr[i]=arr[j];
            arr[j]=tem;
            i++;
            j--;
        }
        print(arr);
    }
}
