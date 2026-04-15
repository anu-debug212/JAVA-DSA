//package Stack;
//import java .util.*;
//public class infix {
//
//    public static void main(String[] args) {
//        String str="9-5+12/6";
//        Stack<Integer>val=new Stack<>();
//        Stack<Integer> op=new Stack<>();
//        for(int i=0;i<str.length();i++){
//            char ch= str.charAt(i);
//            int ascii=(int)ch;
//            //the ascii value of 0 is 48 and that of 9 is 57
//            if(ascii>=48 && ascii<=57){
//                val.push(ascii-48);
//            }
//            else if(op.size()==0) op.push(ch);
//
//            else{
//                if(ch=='+'||ch=='-'){
//                    //work
//                    int v2=val.pop();
//                    int v1=val.pop();
//                    if(op.peek()=='-') val.push(v1-v2);
//                    if(op.peek()=='+') val.push(v1+v2);
//                    if(op.peek()=='/') val.push(v1/v2);
//                    if(op.peek()=='*') val.push(v1*v2);
//                    op.pop();
//                    // now you can push
//                    op.push(ch);
//                }
//                if(ch=='*' || ch=='/'){
//                   if(op.peek()=='*'|| op.peek()=='/'){
//                        //work
//                        int v2=val.pop();
//                        int v1=val.pop();
//                        if(op.peek()=='/') val.push(v1/v2);
//                        if(op.peek()=='*') val.push(v1*v2);
//                        op.pop();
//                        //push
//                       op.push(ch);
//                    }
//                    else op.push(ch);
//
//
//                }
//
//            }
//
//        }
//        // now we want our value wala stack size to be 1
//        while(val.size()>1){
//            // work
//            int v2=val.pop();
//            int v1=val.pop();
//            if(op.peek()=='-') val.push(v1-v2);
//            if(op.peek()=='+') val.push(v1+v2);
//            if(op.peek()=='/') val.push(v1/v2);
//            if(op.peek()=='*') val.push(v1*v2);
//            op.pop();
//
//        }
//        System.out.println(val.peek());
//
//    }
