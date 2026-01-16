public class CheckUniValued {
    //Check if a Binary Tree is univalued or no
    //We have a binary tree. The task is to check if the binary
    // tree is univalued or not. If found to be true, then print 'YES'. Otherwise, print 'NO'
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

    public static boolean univalued(Node root){

        if (root==null){
            return true;
        }
        if (root.left!=null && root.data !=root.left.data){
            return false;
        }
        if (root.right!=null && root.data !=root.right.data){
            return false;
        }
        return univalued(root.left) && univalued(root.right);

    }

    public static void main(String[] args) {

//         0
//        / \                        height =5
//       0   0
//      / \
//     0   0
//         \
//          0
//           \
//            0

        Node root = new Node(0);
        root.left = new Node(0);
        root.left.left = new Node(0);
        root.left.right = new Node(0);
        root.left.right.right = new Node(0);
        root.left.right.right.right = new Node(0);
        System.out.println("Univlued : " +univalued(root));

    }
}
