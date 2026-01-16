import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class MaximumChainLength {

//    You are given n pairs of numbers. In every pair, the first number is always smaller than the second number.
//    A pair (c, d) can come after pair (a, b) if b < c. Find the longest chain which can be formed
//    from a given set of pairs.


    public static void main(String[] args) {


        int pairs[][] = {{5, 24}, {39, 60}, {5, 28}, {27, 40}, {50, 90}};
        ArrayList<Integer> list = new ArrayList<>();


        Arrays.sort(pairs, Comparator.comparingDouble(o -> o[1]));
        int chainEnd = pairs[0][1];
        int chainLen = 1;
        for (int i = 1; i < pairs.length; i++) {
            int chainStart = pairs[i][0];
            if (chainEnd < chainStart) {

                chainLen++;
                chainEnd = pairs[i][1];
            }

        }
        System.out.println("Chain max length ; " + chainLen);

    }

}
