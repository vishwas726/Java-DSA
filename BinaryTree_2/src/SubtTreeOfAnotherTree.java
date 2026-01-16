
import java.util.LinkedList;
import java.util.Queue;

public class SubtTreeOfAnotherTree {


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

    public static class BinaryTree {
        public static int idx = -1;

        public static Node BuildTree(int nodes[]) {
            idx++;
            if (nodes[idx] == -1) {
                return null;
            }
            Node nNode = new Node(nodes[idx]);

            nNode.left = BuildTree(nodes);
            nNode.right = BuildTree(nodes);

            return nNode;
        }

        public static void LevelOrder(Node root) {

            Queue<Node> q = new LinkedList<>();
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

                    System.out.print(currNode.data + " ");
                    if (currNode.left != null) {

                        q.add(currNode.left);

                    }
                    if (currNode.right != null) {
                        q.add(currNode.right);


                    }
                }


            }
        }
    }

    public static boolean isIdentical(Node root, Node subroot) {

        if (root == null && subroot == null) {
            return true;
        } else if (root == null || subroot == null || root.data != subroot.data) {

            return false;
        }
        if (!isIdentical(root.left, subroot.left)) {
            return false;
        }
        if (!isIdentical(root.right, subroot.right)) {

            return false;
        }
        return true;
    }

    public static boolean isSubTree(Node root, Node subroot) {

        if (root == null) {
            return false;
        }

        if (root.data == subroot.data) {
            if (isIdentical(root, subroot)) {
                return true;
            }


        }

        return isSubTree(root.left, subroot) || isSubTree(root.right, subroot);
    }

    public static void main(String[] args) {
        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.BuildTree(nodes);
        tree.LevelOrder(root);

        BinaryTree.idx = -1;

        BinaryTree tree2 = new BinaryTree();
        int nodes2[] = {2, 4, -1, -1, 5, -1, -1};

        Node subroot = tree2.BuildTree(nodes2);
        tree2.LevelOrder(subroot);


        System.out.println(isSubTree(root,subroot));

    }
}

