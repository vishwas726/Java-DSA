import javax.swing.plaf.metal.MetalTheme;

public class KthAncestorOfNode {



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


    public static int KthAncestor(Node root , int n , int k){


    if (root==null){
        return -1;
    }


    if (root.data==n){

        return 0;
    }

    int leftdis=KthAncestor(root.left,n,k);
    int rightdis=KthAncestor(root.right,n,k);

if (leftdis==-1 && rightdis==-1){
    return -1;
}


    int max=Math.max(leftdis,rightdis);

    if (max+1==k){
        System.out.println(root.data);
    }

    return max+1;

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

KthAncestor(root,7,3);


    }

}
