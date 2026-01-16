/*
A pangram is a sentence where every letter of the English alphabet appears at least once.

Given a string sentence containing only lowercase English letters, return true if sentence is a pangram, or false otherwise.
*/
public class pangram2 {
    public static boolean checkIfPangram(String sentence) {

        if (sentence.length() < 26) {
            return false;

        }

        boolean arr[] = new boolean[26];

        for (int i = 0; i < sentence.length(); i++) {

            int at = sentence.charAt(i) - 'a';

            arr[at] = true;

        }

        for (int i = 0; i < 26; i++) {
            if (arr[i] != true) {
                return false;
            }

        }

        return true;

    }

    public static void main(String[] args) {
        System.out.println(checkIfPangram("thequickbrownfoxjumpsoverthelazydog")); // Output: true
        System.out.println(checkIfPangram("leetcode")); // Output: false
    }

}
