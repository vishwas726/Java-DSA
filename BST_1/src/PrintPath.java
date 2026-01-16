import java.util.*;
public class PrintPath {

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



    //static ArrayList<Integer> list = new ArrayList<>();

    public static void RootToLeaf(Node root,ArrayList<Integer>list) {
        if (root == null) {
            return;
        }
        list.add(root.data);
        if (root.left == null && root.right == null) {

            System.out.println(list);

        }




        RootToLeaf(root.left,list);
        RootToLeaf(root.right,list);
        list.remove(list.size() - 1);


    }

    public static void main(String[] args) {


        int values[] = {5, 4, 6, 2, 3, 7};
        Node root = null;


        for (int i = 0; i < values.length; i++) {

            root = insert(root, values[i]);

        }

        inorder(root);
        System.out.println();



        RootToLeaf(root,new ArrayList<>());
    }
}
