public class InOrderTraversal {

public static class Node{

    Node right;
    Node left;
    int data;

    Node(int data){

        this.data=data;
        this.right=null;
        this.left=null;



    }


}

public static class BinaryTree{
    static int idx=-1;
    public static Node BuildTree(int nodes[]){
        idx++;

        if (nodes[idx]==-1){

            return null;
        }

        Node nNode=new Node(nodes[idx]);

        nNode.left=BuildTree(nodes);
        nNode.right=BuildTree(nodes);

        return nNode;
    }



}
    public static void InOrder(Node root){

        if(root==null){

            return;
        }
        InOrder(root.left);
        System.out.print(root.data+" ");
        InOrder(root.right);
    }

    public static void main(String[] args) {
        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        BinaryTree tree=new BinaryTree();


        Node root=tree.BuildTree(nodes);

        InOrder(root);

    }
}
