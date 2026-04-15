package trees;

public class implementation {

    public static class Node {
        int val;
        Node left;   // reference to left child
        Node right;  // reference to right child

        public Node(int val) {
            this.val = val;
            this.left = null;
            this.right = null;
        }
    }


    public static void display(Node root){
        if(root==null) return;
        System.out.println(root.val +" ");
        if(root.left!=null)System.out.println(root.left.val);
        if(root.right!=null)System.out.println(root.right.val);
        display(root.left);
        display(root.right);

    }
    public static void main(String[] args) {
        Node root = new Node(2);
        Node a = new Node(4);
        Node b = new Node(10);

        root.left = a;
        root.right = b;
        Node c=new Node(6);
        Node d=new Node(5);
        a.left=c;
        a.right=d;
        Node e=new Node(11);
        b.right=e;
       display(root);
    }
}
