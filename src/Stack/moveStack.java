package Stack;

import java.util.Stack;
import java.util.Scanner;

public class moveStack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();

//        int n;
//        System.out.println("Enter how many elements you want to insert:");
//        n = sc.nextInt();
//
//        System.out.println("Enter the elements:");
//        for (int i = 0; i < n; i++) {   // FIXED: changed <= to <
//            int x = sc.nextInt();
//            st.push(x);
//        }
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        System.out.println("Stack elements: " + st);
        Stack<Integer> rt=new Stack<>();
        while(st.size()>0){
            rt.push(st.pop());
        }
        System.out.println(rt);
        Stack<Integer> gt=new Stack<> ();
        while(rt.size()>0){
            gt.push(rt.pop());
        }
        System.out.println(gt);
    }
}
