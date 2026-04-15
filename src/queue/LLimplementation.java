package queue;
import java.util.*;
public class LLimplementation {
    public static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }


        public static class queueLl {
            Node head = null;
            Node tail = null;
            int size = 0;

            public void add(int x) {
                Node temp = new Node(x);
                if (size == 0) {
                    head = tail = temp;
                } else {
                    tail.next = temp;
                    tail = temp;

                }
                size++;


            }

            public int peek() {
                if (size == 0) {
                    System.out.println("Queue is empty");
                    return -1;
                }
                int x = head.val;
                head = head.next;
                size--;
                return x;
            }


            public void display() {
                if(size==0){
                    System.out.println("Queue is empty");
                    return;

                }
                Node temp = head;
                while (temp != null) {
                    System.out.println("temp.val");
                    temp = temp.next;
                }
                System.out.println();
            }

        }

        public static void main(String[] args) {
            queueLl q1=new queueLl();
            q1.display();
            q1.add(1);
            q1.add(2);
            q1.add(3);
            q1.add(4);
            q1.display();


        }
    }
}
