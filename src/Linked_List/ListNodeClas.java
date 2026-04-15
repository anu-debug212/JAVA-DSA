package Linked_List;
class Node{
    int val;
    Node next;
    Node (int val){
        this.val=val;
    }

}

public class ListNodeClas {
    public static void main(String[] args) {
        Node a = new Node(10);
       Node b =new Node(20);
        a.next= b;//linkingu
        System.out.println(a);
        System.out.println(b);
        System.out.println(a.next);
        System.out.println(b.next);
       //Node c =new Node(30);
        //Node d =new Node(40);
        //Node e =new Node(50);


    }
}
