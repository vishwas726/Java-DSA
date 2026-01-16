public class MirrorBST {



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

    public static Node Mirror(Node root){

     if (root==null){
         return null;
     }


     Node left=Mirror(root.left);
     Node right=Mirror(root.right);

     root.left=right;
     root.right=left;

     return root;

    }

    public static void main(String[] args) {


        int values[] = {5, 4, 6, 2, 3, 7};
        Node root = null;


        for (int i = 0; i < values.length; i++) {

            root = insert(root, values[i]);

        }

        inorder(root);
        System.out.println();
Mirror(root);
inorder(root);


    }
}
