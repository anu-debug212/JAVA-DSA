package Arrays;

public class Maximum {
    public static void main(String[] args) {
        int[] arr={12,77,88,99,100,24};
        int max=-1;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>max) max=arr[i];
        }
        System.out.println(max);
    }
}
