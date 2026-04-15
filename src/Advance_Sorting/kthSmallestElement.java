package Advance_Sorting;

public class kthSmallestElement {

    static int ans;

        public static void swap(int[] arr,  int i, int j) {
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;

        }
        public static void print(int[] arr) {
            for(int ele: arr){
                System.out.println(ele+"");
            }
            System.out.println();
        }
        public static  int partition(int[] arr, int lo, int hi){
            int mid =(lo+hi)/2;
            int pivot=arr[mid],pivotIdx=mid;
            int smallerCount=0;
            for(int i =lo; i<=hi;i++){
                if(i==mid) continue;
                if(arr[i]<=pivot) smallerCount++;
            }
            int correctIdx=lo + smallerCount;
            //swap arr[pIdx] & arr[cIdx]
            swap(arr,pivotIdx, correctIdx);
            //partition
            int i =lo, j =hi;
            while(i<correctIdx && j>correctIdx) {
                if (arr[i] <= pivot) i++;
                else if (arr[j] > pivot) j--;
                else if (arr[i] > pivot && arr[j] <= pivot)
                    swap(arr, i, j);

            }
            return correctIdx;
        }
        public static void quickSelect(int[] arr,int lo,int hi,int k){
            if(lo>hi) return;
            if(lo==hi){

                if(lo==k-1) ans =arr[lo];
                return;
            }
            //pivot arr[lo] ko sahi jagah rakho
            //& left part me<=pivot
            int Idx=partition(arr,lo,hi);
            if(Idx==k-1) {
                ans =arr[Idx];
                return;

            }
             if (k-1 < Idx) quickSelect(arr,lo,Idx-1,k);
             else quickSelect(arr,Idx+1,hi,k);

        }
        public static void main(String[] args) {
            int[] arr={4,9,1,2,6,5,8};
            int n=arr.length;
            print(arr);
            int k=4;
            ans=-1;
            quickSelect(arr,0,n-1,k);
            System.out.println(ans);

        }
    }

