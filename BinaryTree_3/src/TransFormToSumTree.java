import java.util.LinkedList;
import java.util.Queue;

public class TransFormToSumTree {

public static class Node {

        int data;
        Node left;
        Node right;

        Node(int data) {

            this.data = data;
            this.left = null;
            this.right = null;


        }


    }

    public static void LevelOrder(Node root) {
        Queue<Node> q = new LinkedList<>();
        if (root == null) {
            return;
        }
        q.add(root);
        q.add(null);

        while (!q.isEmpty()) {
            Node currNode = q.remove();
            if (currNode == null) {
                System.out.println();
                if (q.isEmpty()) {

                    break;

                } else {
                    q.add(null);
                }

            } else {
                System.out.print(currNode.data+"  ");
                if (currNode.left != null) {

                    q.add(currNode.left);
                }
                if (currNode.right != null) {
                    q.add(currNode.right);

                }


            }
        }
    }
public static int sumTree(Node root){

    if (root==null){
        return 0;
    }

    int left=sumTree(root.left);
    int right=sumTree(root.right);

    int data = root.data + right+left;

    root.data=left+right;

    return data;

}
    public static void main(String[] args) {



        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.right.left=new Node(6);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(7);
        System.out.println("Before : ");
LevelOrder(root);

        System.out.println();
        System.out.println("After : ");
        sumTree(root);
LevelOrder(root);

    }
}
