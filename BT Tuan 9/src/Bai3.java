import java.util.Scanner;

class Node{
    Node left;
    Node right;
    int data;
    Node(int data){
        this.data = data;
        left = null;
        right = null;
    }

}
class Solution{
    public static void preOrder(Node root){
        if (root == null){
            return;
        }
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }
    public static Node insert(Node root, int data){
        if (root == null){
            return new Node(data);
        } else if (root.data < data){
            root.right = insert(root.right, data);
        } else {
            root.left = insert(root.left,data);
        }
        return root;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        Node root = null;
        while (t-- > 0){
            int data = sc.nextInt();
            root = insert(root,data);
        }
        sc.close();
        preOrder(root);
    }

}
