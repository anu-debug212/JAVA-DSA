package Linked_List;

public class ShallowCopyOfANode {
    public static void main(String[] args) {
        Node  a =new Node(100);
        System.out.println(a.val);
        Node temp= a;//shallow copy of a
        System.out.println(a);
        System.out.println(temp);

    }
}
