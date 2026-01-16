public class Valid_BST {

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

    public static Node insert(Node root, int val) {
        if (root == null) {

            Node nNode = new Node(val);
            return nNode;

        }

        if (root.data > val) {


            root.left = insert(root.left, val);
        } else {

            root.right = insert(root.right, val);
        }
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

    public static void printInRange(Node root, int min, int max) {

        if (root == null) {
            return;
        }

        if (root.data >= min && root.data <= max) {


            printInRange(root.left, min, max);
            System.out.print(root.data + " ");
            printInRange(root.right, min, max);
        } else if (root.data < min) {

            printInRange(root.left, min, max);

        } else {


            printInRange(root.right, min, max);
        }


    }


    public static boolean Valid(Node root, Node min, Node max) {

        if (root == null) {
            return true;
        }

        if (min != null && root.data <= min.data) {
            return false;
        }
        if (max != null && root.data >= max.data) {
            return false;
        }
        return Valid(root.left, min, root) && Valid(root.right, root, max);
    }



    public static void main(String[] args) {
        int values[] = {5, 4, 6, 2, 3, 7};
        Node root = null;


        for (int i = 0; i < values.length; i++) {

            root = insert(root, values[i]);

        }

        inorder(root);
        System.out.println();


        printInRange(root, 6, 7);
        System.out.println(Valid(root, null, null));
    }
}
