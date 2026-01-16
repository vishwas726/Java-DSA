import java.util.LinkedList;
import java.util.Queue;

public class SortedArrayToBalancedBST {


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

    public static Node build(int arr[], int start, int end) {
        if (start > end) {

            return null;
        }


        int mid = (start + end) / 2;

        Node root = new Node(arr[mid]);

        root.left = build(arr, start, mid - 1);
        root.right = build(arr, mid + 1, end);

        return root;


    }


    public static void inorder(Node root) {

        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);

    }

    public static void Level(Node root) {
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

//           8
//          / \
//         5   11
//        / \  / \
//        3 6  10 12


    public static void main(String[] args) {
//        int values[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int values[] = {3, 5, 6, 8, 10, 11, 12};
        Node root = build(values, 0, values.length - 1);

        inorder(root);
        System.out.println();
        Level(root);

    }


}
