public class Substring {
    public static void sub(String str,int si ,int ei) {
        String sub="";
        for (int i = si; i <ei ; i++) {
            sub+=str.charAt(i);

        }
        System.out.println(sub);
    }
    public static void main(String[] args) {
        String str="Vishwas";
        //sub(str,1,6);
        System.out.println(str.substring(1,6)); //inbuilt function
    }

}
