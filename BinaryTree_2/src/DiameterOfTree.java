import java.util.LinkedList;
import java.util.Queue;

public class DiameterOfTree {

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

        public static Node buildTree(int[] nodes) {
            idx++;
            if (nodes[idx] == -1) {
                return null;
            }
            Node nNode = new Node(nodes[idx]);
            nNode.left = buildTree(nodes);
            nNode.right = buildTree(nodes);
            return nNode;
        }

        public static void levelOrder(Node root) {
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

        public static int height(Node root) {
            if (root == null) {
                return 0;
            }
            int lh = height(root.left);
            int rh = height(root.right);
            return Math.max(lh, rh) + 1;
        }

        public static int diameter(Node root) { // O(n^2)
            if (root == null) {
                return 0;
            }
            int lh = height(root.left);
            int rh = height(root.right);
            int ld = diameter(root.left);
            int rd = diameter(root.right);
            return Math.max(Math.max(ld, rd), lh + rh + 1);
        }

        public static class Info {
            int height;
            int dia;

            Info(int height, int dia) {
                this.dia = dia;
                this.height = height;
            }
        }

        public static Info diameter2(Node root) { // O(n)
            if (root == null) {
                return new Info(0, 0);
            }
            Info leftInfo = diameter2(root.left);
            Info rightInfo = diameter2(root.right);
            int diameter = Math.max(Math.max(leftInfo.dia, rightInfo.dia),
                    leftInfo.height + rightInfo.height + 1);
            int height = Math.max(leftInfo.height, rightInfo.height) + 1;
            return new Info(height, diameter);
        }
    }

    public static void main(String[] args) {
        int[] nodes = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);

        tree.levelOrder(root);
        System.out.println("Height Of Tree  : " + tree.height(root));
        System.out.println("Diameter of tree : " + tree.diameter(root));
        System.out.println("Diameter of tree  opti: " + tree.diameter2(root).dia);
        System.out.println("------------------------------------------------------");

        root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.left.right.right = new Node(6);
        root.left.right.right.right = new Node(7);
        root.right = new Node(3);
        tree.levelOrder(root);

        System.out.println("Height : " + tree.height(root));
        System.out.println("Diameter of tree : " + tree.diameter(root));
        System.out.println("Diameter of tree  opti: " + tree.diameter2(root).dia);
        System.out.println("-------------------------------------------");
    }
}
