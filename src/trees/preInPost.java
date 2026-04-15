package trees;
import java.util.*;
public class preInPost {
    public static class Node{
        int val;
        Node left;   // reference to left child
        Node right;  // reference to right child

        public Node(int val) {
            this.val = val;
            this.left = null;
            this.right = null;
        }
    }
    public static void preorder(Node root){
        if(root==null) return;
        System.out.println(root.val);
        preorder(root.left);
        preorder(root.right);
    }
    public static void inorder(Node root){
        if(root==null) return ;
        inorder(root.left);
        System.out.println(root.val);
        inorder(root.right);
    }
    public static void postorder(Node root){
        if(root==null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.println(root.val);
    }
    public static void nthlevel(Node root,int n) {
        if (root == null) return;
        if(n==1){
        System.out.println(root.val + " ");
        return;}

        nthlevel(root.left, n - 1);
        nthlevel(root.right, n - 1);
    }
    public static int height(Node root){
        if(root==null) return 0;
        if(root.left==null || root.right==null)return 0;
        return 1+Math.max(height(root.left),height(root.right));
    }
    public static void bfs(Node root){
        Queue<Node>  q=new LinkedList<>();
         if(root!=null)q.add(root);
        while(q.size()>0){
            Node temp=q.peek();
            if(temp.left!=null) q.add(temp.left);
            if(temp.right!=null) q.add(temp.right);
            System.out.println(temp.val);
            q.remove();
        }
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        Node a = new Node(2);
        Node b = new Node(3);

        root.left = a;
        root.right = b;
       Node c=new Node(4);
        Node d=new Node(5);
        a.left=c;
        a.right=d;
        Node e=new Node(6);
        b.right=e;
//        int level=height(root)+1;
//        for(int i=1;i<=level;i++){
//            nthlevel(root,i);
//            System.out.println();
//        }
        bfs(root);

    }
}
