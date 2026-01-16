public class Main {
    public static int lengthOfLastWord(String s) {
        int length = 0;

        // Skip trailing spaces
        int i = s.length() - 1;
        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }

        // Count the length of the last word
        while (i >= 0 && s.charAt(i) != ' ') {
            length++;
            i--;
        }

        return length;

//Shortcut time consume
//        String[] arr = s.split(" ");
//        int n = arr.length;
//        return arr[n-1].length();

    }
    public static void main(String[] args) {
      String  s = "Hello World";
      s = "   fly me   to   the moon  ";

        System.out.println(lengthOfLastWord(s));
    }
}