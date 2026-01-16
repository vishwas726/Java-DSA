public class BuidBST {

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

    public static boolean search(Node root, int data){

        if (root==null){

            return false;
        }
        if (root.data==data){
            return true;

        }
        if (root.data>data){


            return search(root.left,data);
        }else {

            return search(root.right,data);
        }


    }

    public static void main(String[] args) {
        BuidBST tree = new BuidBST();
        int values[] = {5, 4, 6, 2, 3, 7};
        Node root = null;


        for (int i = 0; i < values.length; i++) {

            root=insert(root, values[i]);

        }

        inorder(root);
        System.out.println();
        System.out.println("7  found or not : ");
        System.out.println(search(root,7));
    }
}
