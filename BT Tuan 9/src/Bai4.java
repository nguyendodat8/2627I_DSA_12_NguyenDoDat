import java.util.Scanner;

class Node1 {
    int data;
    Node1 left;
    Node1 right;
    Node1(int data){
        this.data = data;
        left = null;
        right = null;
    }

}
class Solution1{
    public static Node1 lca(Node1 root, int v1, int v2){
        if (root == null){
            return null;
        }

        if (root.data > v1 && root.data > v2){
            return lca(root.left,v1,v2);
        }
        if (root.data < v1 && root.data < v2){
            return lca(root.right,v1,v2);
        }
        return root;

    }
    public static Node1 insert(Node1 root, int data) {
        if(root == null) {
            return new Node1(data);
        } else {
            Node1 cur;
            if(data <= root.data) {
                cur = insert(root.left, data);
                root.left = cur;
            } else {
                cur = insert(root.right, data);
                root.right = cur;
            }
            return root;
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        Node1 root = null;
        while (t-- > 0){
            int data = sc.nextInt();
            root = insert(root,data);
        }
        int v1 = sc.nextInt();
        int v2 = sc.nextInt();
        sc.close();
        Node1 ans = lca(root,v1,v2);
        System.out.println(ans.data);
    }

}
