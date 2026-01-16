public class LowestCommonAncestorOptimized {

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

    public static Node LCA(Node root, int a , int b){


         if (root==null || root.data==a || root.data==b){


             return root;
         }

         Node left=LCA(root.left,a,b);
         Node right=LCA(root.right,a,b);


         if (right==null){

             return left;
         }
         if (left==null){

             return right;

         }

         return root;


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
        root.right = new Node(3);
//
//        root.right.right = new Node(7);

        root.left = new Node(2);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.left.right.right = new Node(6);
        root.left.right.right.right = new Node(7);

        System.out.println(LCA(root,4,7).data);

    }
}
