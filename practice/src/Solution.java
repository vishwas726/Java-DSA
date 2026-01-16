




public class Solution {
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static int sum = 0;
    public static String st = "";

    public static int sumNumbers(TreeNode root) {

        sum(root);
        return sum;

    }

    static void sum(TreeNode root) {

        if (root.left == null && root.right==null) {

            int num;
            if (!st.isEmpty()) {
                num = Integer.parseInt(st);
            } else {
                num = 0;
            }
            sum += num;
            System.out.print(sum);
            return;
        }




        String str1 = String.valueOf(root.val);

        st=st+ str1;
        sum(root.left);
        sum(root.right);

        if (!st.isEmpty()) {
            st = st.substring(0, st.length() - 1);
        }

    }


    public static void main(String[] args) {

        TreeNode root=new TreeNode(1);
        root.left=new TreeNode(2);
        root.right=new TreeNode(3);
        sumNumbers(root);


    }

}
