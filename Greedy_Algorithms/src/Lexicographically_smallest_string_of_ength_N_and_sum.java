public class Lexicographically_smallest_string_of_ength_N_and_sum {
//We have two integers N and K. The task is to print the lexicographically smallest string of length N consisting
// of lower-case English alphabets such that the sum of the characters of the string
// equals to K where a' = 1 , b' = 2 ' c' = 3 and 'z' = 26.

    public static String Lexi(int n, int k) {

        StringBuilder sb = new StringBuilder("");
        int total_char = n;
        int csum = k;
        while (total_char > 0) {

            if ((total_char - 1) * 26 >= (csum - 1)) {
                sb.append('a');
                csum--;

            } else {

                int position = csum % 26;

                if (position == 0) {

                    sb.append('z');
                    csum -= 26;
                } else {

                    sb.append((char) (position - 1 + 'a'));
                    csum -= position;

                }


            }
            total_char--;

        }
        return sb.toString();

    }


    public static void main(String[] args) {

        System.out.println(Lexi(5, 42));

    }

}
