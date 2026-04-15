package Stack;
import java.util.Stack;
public class bottom {
    public static void pushAtBottom(Stack<Integer> st, int data){
        if(st.isEmpty()){
            st.push(data);
            return;
        }
        int top=st.pop();
        pushAtBottom(st,data);
        st.push(top);

    }
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        System.out.println(st);
        int element=5;
        pushAtBottom(st,element);
        System.out.println("stack after pushing" + element +"at bottom"+st);

    }
}
