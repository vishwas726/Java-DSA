import java.util.Stack;

public class ReverseString {

    public static void main(String[] args) {
        String s="Vishwas";

        reverse(s);
s="hellow";
reverse(s);

    }

    private static void reverse(String s) {
        Stack<Character>st=new Stack<>();

        int i=0;
        while (i<s.length()){

            st.push(s.charAt(i));
            i++;

        }
        StringBuilder sb=new StringBuilder("");
        while (!st.isEmpty()){

            sb.append(st.pop());

        }
        System.out.println(sb);

    }
}
