import java.util.*;
public class SumOfNodes {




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

            static int idx = -1;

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

            public static int countNode(Node root) {
                if (root == null) {
                    return 0;
                }

                int lh = countNode(root.left);
                int rh = countNode(root.right);

                return lh + rh + 1;


            }
            public static int sumNode(Node root){

                if (root==null){
                    return 0;
                }

                int ls=sumNode(root.left);
                int rs=sumNode(root.right);

                return root.data+ls+rs;

            }

        }

        public static void main(String[] args) {


            int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};

            BinaryTree tree=new BinaryTree();
            Node root=  tree.BuildTree(nodes);

            tree.LevelOrder(root);

            System.out.println(" Total Nodes : " + tree.countNode(root));
            System.out.println(" Total Edges : " + ( tree.countNode(root) -1));

            System.out.println("Sum of Nodes : " + tree.sumNode(root));

        }


    }


