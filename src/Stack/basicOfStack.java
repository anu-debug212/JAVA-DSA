package Stack;
import java.util.Stack;
public class basicOfStack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(23);
        st.push(90);
        st.push(5);

        // peek
        System.out.println("Peek element: " + st.peek());

        // print the whole stack directly
        System.out.println("Full stack: " + st);

        // print stack like a real stack (top -> bottom)
        System.out.println("Stack (top to bottom):");
        for (int i = st.size() - 1; i >= 0; i--) {
            System.out.println(st.get(i));
        }
    }
}
