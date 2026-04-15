package queue;
import java.util.*;
public class arrayImplementation {
    public static class queueA{
        int f=-1,r=-1;
        int[] arr=new int[100];
        int size=0;
        public void  add(int val) {
            if(r==arr.length-1){
                System.out.println("queue is full");
                return;
            }
            if(f==-1) {
                //queue is empty
                f=r=0;
                arr[0]=val;

            }
           else{
               arr[r+1]=val;
               r++;
            }
           size++;

        }
        public int remove(){
            if(size==0){
                System.out.println("size is empty");
                return -1;

            }
            f++;
            size--;
            return arr[f-1];
        }
        public int peek(){
            if(size==0){
                System.out.println("queue9 is empty");
                return -1;

            }
            return arr[f];
        }
        public boolean isEmpty(){
            if(size==0) return true;
            else return false;
        }
        public void display(){
            if(size==0){
                System.out.println("queue is empty");
            }
            else{
                for (int i = f; i <=r ; i++) {
                    System.out.println(arr[i]+" ");
                    
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        queueA A=new queueA();
        A.display();
       A.add(1);
        A.add(2);
        A.add(3);
        A.add(4);
        A.add(5);
        A.display();
        A.remove();
        A.display();

    }
}
