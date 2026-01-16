import java.util.*;

public class Delete_leaf_nodes {
    //We have a binary tree and a target integer x. Delete all the leaf nodes having the value x.
    // Additionally, delete any newly formed leaves with the target value x as well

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
        q.add(root);
        q.add(null);

        while (!q.isEmpty()) {

            Node curr = q.remove();
            if (curr == null) {
                System.out.println();
                if (q.isEmpty()) {

                    break;
                } else {
                    q.add(null);
                }

            } else {


                System.out.print(curr.data + " ");

                if (curr.left != null) {

                    q.add(curr.left);
                }
                if (curr.right != null) {

                    q.add(curr.right);
                }

            }


        }


    }

    public static Node delete(Node root, int data) {

        if (root == null) {

            return null;
        }

        root.left = delete(root.left, data);

        root.right = delete(root.right, data);

        if (root.data == data && root.left == null && root.right == null) {

            return null;
        }


//        if (right){
//
//            root.right=null;
//        }
//        if (left){
//
//            root.left=null;
//        }


        return root;

    }

    public static void main(String[] args) {


//         1
//        / \                        height =5
//       2   3
//      / \
//     4   5
//         \
//          7
//           \
//            7

        Node root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.left.right.right = new Node(7);
        root.left.right.right.right = new Node(7);
        delete(root, 7);
        LevelOrder(root);

    }


}
