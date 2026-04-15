package Advance_Sorting;

public class mergeSort2 {

    // Function to merge two sorted halves
    public static void conquer(int[] arr, int si, int mid, int en) {
        int[] merge = new int[en - si + 1];

        int idx1 = si;
        int idx2 = mid + 1;
        int x = 0;

        // Merge the two halves into merge[]
        while (idx1 <= mid && idx2 <= en) {
            if (arr[idx1] <= arr[idx2]) {
                merge[x++] = arr[idx1++];
            } else {
                merge[x++] = arr[idx2++];
            }
        }

        // Copy remaining elements from left half
        while (idx1 <= mid) {
            merge[x++] = arr[idx1++];
        }

        // Copy remaining elements from right half
        while (idx2 <= en) {
            merge[x++] = arr[idx2++];
        }

        // Copy merged elements back to original array
        for (int i = 0, j = si; i < merge.length; i++, j++) {
            arr[j] = merge[i];
        }
    }

    // Function to recursively divide and sort the array
    public static void divide(int[] arr, int si, int en) {
        if (si >= en) return;

        int mid = si + (en - si) / 2;

        // Divide the array into two halves
        divide(arr, si, mid);
        divide(arr, mid + 1, en);

        // **Conquer (merge) the sorted halves**
        conquer(arr, si, mid, en);
    }

    public static void main(String[] args) {
        int[] arr = {6, 3, 9, 5, 2, 8};
        int n = arr.length;

        divide(arr, 0, n - 1);

        System.out.println("Sorted array:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

