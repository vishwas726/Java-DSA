public class LargestBST_inBinnaryTree {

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

    public static class Info {

        int size;
        int min;
        int max;

        boolean isBST;

        Info(boolean isBST, int min, int max, int size) {

            this.isBST = isBST;
            this.max = max;
            this.min = min;
            this.size = size;


        }


    }

    public static int maxsize = 0;

    public static Info largest(Node root) {
        if (root == null) {
            return new Info(true, Integer.MAX_VALUE, Integer.MIN_VALUE, 0);

        }


        Info leftInfo = largest(root.left);
        Info rightInfo = largest(root.right);

        int size = leftInfo.size + rightInfo.size + 1;
        int min = Math.min(root.data, Math.max(rightInfo.min, leftInfo.min));
        int max = Math.max(root.data, Math.max(rightInfo.max, leftInfo.max));

        if (leftInfo.max >= root.data || rightInfo.min <= root.data) {


            return new Info(false, min, max, size);
        }
        if (leftInfo.isBST && rightInfo.isBST) {
             maxsize=Math.max(maxsize, size);
            return new Info(true, min, max, size);
        }

        return new Info(false, min, max, size);
    }


    public static void main(String[] args) {


//               50
//            /       \
//     30                60                 ans=5
//    /    \          /      \
//   2      20      45          70
//                             /    \
//
//                          65       80

        Node root = new Node(50);
        root.left = new Node(30);
        root.left.left = new Node(2);
        root.left.right = new Node(20);
        root.right = new Node(60);
        root.right.left = new Node(45);
        root.right.right = new Node(70);
        root.right.right.left = new Node(65);
        root.right.right.right = new Node(80);


//           60                 ans=5
//        /      \
//      45          70
//                /    \
//
//             65       80

       largest(root);
        System.out.println(maxsize);
    }
}
