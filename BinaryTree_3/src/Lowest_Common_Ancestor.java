import java.util.ArrayList;

public class Lowest_Common_Ancestor {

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
    public static boolean getPath(Node root,int n,ArrayList<Node>path){


        if (root==null){
            return false;
        }  path.add(root);
        if (root.data==n){
            return true;
        }

        boolean foundLeft=getPath(root.left,n,path);
        boolean foundRight=getPath(root.right,n,path);


        if (foundLeft || foundRight){
            return true;
        }


        path.remove((path.size()-1));
        return false;


    }

    public static Node LCA(Node root,int n1,int n2){
        if (root == null)
            return null;

        ArrayList<Node>path1=new ArrayList<>();
        ArrayList<Node>path2=new ArrayList<>();


//        getPath(root.left,n1,path1);
//        getPath(root.right,n2,path2);

        if (!getPath(root, n1, path1) || !getPath(root, n2, path2))
            return null;
//        LCA(root.left,n1,n2);
//        LCA(root.right,n1,n2);

        int i;
        for ( i = 0; i <path1.size() && i<path2.size() ; i++) {
            if (path1.get(i) != path2.get(i)){

                break;
            }
        }
        Node lca=path1.get(i-1);
        return lca;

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

        LCA(root,3,2);
        System.out.println("Lowest Common Ancestor (Approach1) : " + LCA(root,4,5).data);
    }
}