import java.util.HashMap;

public class Find_All_Duplicate_Subtrees {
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

    static HashMap<String, Integer> m=new HashMap<>();

    public static String inorder(Node node) {
        if (node == null)
            return "";

        String str = "(";
        str += inorder(node.left);
        str += Integer.toString(node.data);
        str += inorder(node.right);
        str += ")";

        if (m.get(str) != null && m.get(str)==1 )
            System.out.print( str + " ");

        if (m.containsKey(str))
            m.put(str, m.get(str) + 1);
        else
            m.put(str, 1);

        return str;


    }

    public static void finddublicate(Node root) {
        inorder(root);

    }

    public static void main(String[] args) {


//         1
//        / \                        height =5
//       2   6
//      / \   \
//     4   5   7
//         \
//          6
//           \
//            7

        Node root = new Node(1);
        root.right = new Node(6);

        root.right.right = new Node(7);

        root.left = new Node(2);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.left.right.right = new Node(6);
        root.left.right.right.right = new Node(7);

        finddublicate(root);

    }
}
