import java.util.*;

public class ConvertBST_To_BalancedBST {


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

//    public static Node build(int arr[], int start, int end) {
//        if (start > end) {
//
//            return null;
//        }
//
//
//        int mid = (start + end) / 2;
//
//        Node root = new Node(arr[mid]);
//
//        root.left = build(arr, start, mid - 1);
//        root.right = build(arr, mid + 1, end);
//
//        return root;
//
//
//    }

    public static void inorder(Node root) {

        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);

    }

    public static void inorderSeq(Node root, ArrayList<Integer> list) {
        if (root == null) {
            return ;
        }
        inorderSeq(root.left, list);
        list.add(root.data);
        inorderSeq(root.right, list);


    }

    public static Node BuildBalanced(ArrayList<Integer> list, int start, int end) {

        if (start > end) {

            return null;

        }

        int mid = (start + end) / 2;

        Node root = new Node(list.get(mid));

        root.left = BuildBalanced(list, start, mid - 1);
        root.right = BuildBalanced(list, mid + 1, end);

        return root;


    }

    public static Node ConvertToBalanced(Node root) {
        ArrayList<Integer> list = new ArrayList<>();
        //we alredy know that inorder of any balaanced binary search tree is sorted
        //so we can store values in array in inorder

        inorderSeq(root, list);


        return BuildBalanced(list, 0, list.size() - 1);


    }


    public static void main(String[] args) {

        int values[] = {3, 5, 6, 8, 10, 11, 12};
        //Now We maked Valid But UnBalanced Tree

        Node root = new Node(8);
        root.left = new Node(6);
        root.left.left = new Node(5);
        root.left.left.left = new Node(3);

        root.right = new Node(10);
        root.right.right = new Node(11);
        root.right.right.right = new Node(12);
        Level(root);
//           8
//         /   \
//        6    10
//        /     \
//        5     11
//        /      \
//        3      12
        System.out.println("__________________________________________________________________________");

        // Conver it to Balanced

//           8
//         /    \
//       5       11
//      /  \    /  \
//      3  6   10   12

        

        root = ConvertToBalanced(root);

        Level(root);


    }


}
