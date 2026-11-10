import java.util.Scanner;
import java.util.Vector;

class Tree {
    Vector<Integer> values;
    private int count;
    Tree(){
        this.values = new Vector<Integer>();
        this.count = 0;
    }
    static class Node {
        int data;
        Node left;
        Node right;

        Node() {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    boolean checkBST(Node root){
        return isBST(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }
    private static boolean isBST(Node node,long min,long max){
        if (node == null){
            return true;

        }
        if (node.data <= min || node.data >= max){
            return false;
        }
        return isBST(node.left,min,node.data) && isBST(node.right,node.data,max);
    }
    void inOrder(Node root, int levels){
        if (root != null){
            if (levels > 0){
                root.left = new Node();
                inOrder(root.left, levels - 1);
            }
            root.data = values.elementAt(count);
            count++;
            if (levels > 0){
                root.right = new Node();
                inOrder(root.right,levels - 1);
            }
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) return;
        int height = sc.nextInt();
        Tree tree = new Tree();


        int totalNodes = (int) Math.pow(2, height + 1) - 1;

        for (int i = 0; i < totalNodes; i++) {
            if (sc.hasNextInt()) {
                tree.values.add(sc.nextInt());
            }
        }


        Node root = new Node();
        tree.inOrder(root, height);


        System.out.println((tree.checkBST(root) == true) ? "Yes" : "No");

        sc.close();
    }



}
