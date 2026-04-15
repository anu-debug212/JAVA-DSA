package Advance_Sorting;  // Remove this line if you're not using a package

public class inversionCount {
    static int count;

    public static void print(int[] arr) {
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
    }

    public static void inversion(int[] a, int[] b) {
        int i = 0, j = 0;
        while (i < a.length && j < b.length) {
            if (a[i] > b[j]) {
                count += (a.length - i);
                j++;
            } else {
                i++;
            }
        }
    }
    // Fixed: Added closing brace for `inversion()` method

    public static void merge(int[] a, int[] b, int[] c) {
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) c[k++] = a[i++];
            else c[k++] = b[j++];
        }
        while (j < b.length) c[k++] = b[j++];
        while (i < a.length) c[k++] = a[i++];
    }

    public static void mergesort(int[] arr) {
        int n = arr.length;
        if (n == 1) return; // Base case

        int[] a = new int[n / 2];
        int[] b = new int[n - n / 2];

        // Copy elements in the subarray
        for (int i = 0; i < n / 2; i++) {
            a[i] = arr[i];
        }
        for (int i = 0; i < n - n / 2; i++) {
            b[i] = arr[i + n / 2];
        }

        mergesort(a);
        mergesort(b);
        inversion(a, b);  // Count inversions
        merge(a, b, arr);  // Merge the sorted arrays
    }

    public static void main(String[] args) {
        int[] arr = {80, 30, 50, 20, 60, 10, 70, 40};
        print(arr);
        mergesort(arr);
        print(arr);
        System.out.println("Inversion Count: " + count);
    }
}
