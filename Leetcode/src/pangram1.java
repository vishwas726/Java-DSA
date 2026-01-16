/*
A pangram is a sentence where every letter of the English alphabet appears at least once.

Given a string sentence containing only lowercase English letters, return true if sentence is a pangram, or false otherwise.
*/
public class pangram1 {

        public static boolean checkIfPangram(String sentence) {
            if (sentence.length() < 26) {
                return false;
            }

            int bitmask = 0;

            for (int i = 0; i < sentence.length(); i++) {
                int bit = sentence.charAt(i) - 'a';
                bitmask |= (1 << bit);
            }

            return bitmask == ((1 << 26) - 1);
        }

    public static void main(String[] args) {
        System.out.println(checkIfPangram("thequickbrownfoxjumpsoverthelazydog")); // Output: true
        System.out.println(checkIfPangram("leetcode")); // Output: false
    }
    }


