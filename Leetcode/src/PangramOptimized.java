public class PangramOptimized {

    public static boolean checkIfPangram(String sentence) {


        char ch = 'a';

        for (int i = 0; i < 26; i++) {
            if (sentence.contains(String.valueOf(ch))) {
                ch++;

            } else return false;
        }
        return true;
    }

        public static void main(String[] args) {

            System.out.println(checkIfPangram("thequickbrownfoxjumpsoverthelazydog")); // Output: true
            System.out.println(checkIfPangram("leetcode")); // Output: false


    }
}
