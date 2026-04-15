package Stack;
import java.util.Stack;

public class removeConsecutiveSub {
    public static int[] remove(int[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            if (st.isEmpty() || st.peek() != arr[i]) {
                st.push(arr[i]);
            } else {
                // If consecutive element found
                if (i == n - 1 || arr[i] != arr[i + 1]) {
                    st.pop();
                }
            }
        }

        // Build result array from stack
        int[] res = new int[st.size()];
        for (int j = res.length - 1; j >= 0; j--) {
            res[j] = st.pop();
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,2,3,10,10,10,4,4,5,7};
        int[] resu = remove(arr);

        for (int i = 0; i < resu.length; i++) {
            System.out.print(resu[i] + " ");
        }
    }
}
