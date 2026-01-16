import java.util.Arrays;

public class CheckAnagrams {
    public static void check(String str1, String str2) {
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();
        if (str1.length() == str2.length()) {
            char a[] = str1.toCharArray();
            char b[] = str2.toCharArray();
            Arrays.sort(a);
            Arrays.sort(b);
            if (Arrays.equals(a, b)) {
                System.out.println("Its Anagram");
            } else {
                System.out.println("Its Not Anagram");
            }

        } else {
            System.out.println("Its Not Anagram");
        }
    }

    public static void main(String[] args) {
        check("earth", "heart");
        check("na", "an");
        check("ear", "ere");

    }
}
