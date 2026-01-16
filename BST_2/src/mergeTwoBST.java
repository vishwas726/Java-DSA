import java.util.ArrayList;

public class mergeTwoBST {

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

public static Node createBST(ArrayList<Integer>arr , int start , int end){

        if (start>end){
            return null;
        }

        int mid=(start+end)/2;

        Node nNode=new Node(arr.get(mid));
        nNode.left=createBST(arr,start,mid-1);
        nNode.right=createBST(arr,mid+1,end);

        return nNode;


}
    public static Node MergeBst(Node root1, Node root2){
        ArrayList<Integer>l1=new ArrayList<>();
        inorder(root1,l1);
        ArrayList<Integer>l2=new ArrayList<>();
        inorder(root2,l2);
        int i=0,j=0;
        ArrayList<Integer>arr=new ArrayList<>();
        while (i<l1.size()  && j<l2.size()){

            if (l1.get(i) < l2.get(j)){

                arr.add(l1.get(i));
                i++;
            }else {

                arr.add(l2.get(j));
                j++;
            }


        }

        while (i<l1.size()){

            arr.add(l1.get(i));
            i++;
        }
        while (j<l2.size()){

            arr.add(l2.get(j));
            j++;
        }


      return createBST(arr,0,arr.size()-1);

    }


    public static void inorder(Node root, ArrayList<Integer> l) {
        if (root == null) {
            return;
        }
        inorder(root.left, l);
        l.add(root.data);
        inorder(root.right, l);


    }

    public static void inorder(Node root){

        if (root==null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);


    }

    public static void main(String[] args) {
        Node root1 = new Node(2);
        root1.left = new Node(1);
        root1.right = new Node(4);
//
//            2
//        /      \
//     1            4


        Node root2 = new Node(9);
        root2.left = new Node(3);
        root2.right = new Node(12);

//         9
//     /      \
//     3      12


        inorder(MergeBst(root1,root2));





    }


}
