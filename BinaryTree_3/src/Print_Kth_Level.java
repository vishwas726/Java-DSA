import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.ReentrantLock;

public class Print_Kth_Level {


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


    public static void LevelOrderKthLevel(Node root, int k) {

        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        int level = 1;
        while (!q.isEmpty()) {

            Node curr = q.remove();
            if (curr == null) {
                level++;
                if (q.isEmpty()) {

                    break;
                } else {
                    q.add(null);
                }

            } else {

                if (level == k) {
                    System.out.print(curr.data+" ");
                }
                if (curr.left != null) {

                    q.add(curr.left);
                }
                if (curr.right != null) {

                    q.add(curr.right);
                }

            }


        }


    }

    public static void RecursionKthLevel(Node root, int k , int level) {

        if(root==null){

            return;
        }

        if (level==k){
            System.out.print(root.data+" ");
        }
        RecursionKthLevel(root.left,k,level+1);

        RecursionKthLevel(root.right,k,level+1);
    }

    public static void main(String[] args) {


//         1
//        / \                        height =5
//       2   3
//      / \
//     4   5
//         \
//          6
//           \
//            7

        Node root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.left.right.right = new Node(6);
        root.left.right.right.right = new Node(7);

        root.right = new Node(3);
        System.out.print("Using Level Order :  ");
        LevelOrderKthLevel(root,2);
        System.out.println();
        System.out.print("Using Recursion : ");
       RecursionKthLevel(root,2,1);
    }
}
