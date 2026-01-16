import static java.lang.Character.toUpperCase;

public class ToUpperCase {

    public static String upper(String str) {
        StringBuilder sb=new StringBuilder("");
        char ch=str.charAt(0);
        sb.append(toUpperCase(ch));
        for (int i = 1; i <str.length() ; i++) {
            if (str.charAt(i) ==' ' && i< str.length()-1) {
                sb.append(" ");
                i++;
                ch= str.charAt(i);
                sb.append(toUpperCase(ch));


            }
            else {
                sb.append(str.charAt(i));
            }

        }
        return sb.toString();

    }
    public static void main(String[] args) {
        String str="hii my name is vishwas";
        System.out.println(upper(str));

    }
}
