public class DeleteNode {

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

    public static void inorder(Node root) {
        if (root == null) {

            return;
        }


        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);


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

    public static Node deletenode(Node root, int n) {

        if (root == null) {

            return root;
        }

        if (root.data > n) {


            root.left = deletenode(root.left, n);


        } else if (root.data < n) {

            root.right = deletenode(root.right, n);


        } else {

            if (root.left == null && root.right == null) {

                return null;
            }
            if (root.right == null) {

                return root.left;

            } else if (root.left == null) {

                return root.right;
            }

            Node IS = find(root.right); //find left most in right

            root.data = IS.data;

            root.right = deletenode(root.right, IS.data);


        }


        return root;

    }

    public static Node find(Node root) {
        while (root.left != null) {

            root = root.left;

        }
        return root;

    }

    public static void main(String[] args) {
        int values[] = {8, 5, 3, 1, 4, 6, 10, 11, 14};
        Node root = null;


        for (int i = 0; i < values.length; i++) {

            root = insert(root, values[i]);

        }

        inorder(root);
        System.out.println();
        deletenode(root, 8);
        inorder(root);


        System.out.println();
        deletenode(root, 6);
        inorder(root);

        System.out.println();
        deletenode(root, 3);
        inorder(root);
    }
}
