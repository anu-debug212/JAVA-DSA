package insertionSort;
public class insertionsort {
    static void insertsSort(int[] a){
        int n=a.length;
        for (int i = 1; i <n ; i++) {
            int j=i;
            while(j>0 && a[j]<a[j-1]){
                int temp=a[j];
                a[j]=a[j-1];
                a[j-1]=temp;
                j--;
            }

        }
    }
    public static void main(String[] args) {
        int[] arr={1,10,5,4,8,9,12};
        insertsSort(arr);
        for(int val:arr){
            System.out.println(val+ " ");
        }


    }
}
