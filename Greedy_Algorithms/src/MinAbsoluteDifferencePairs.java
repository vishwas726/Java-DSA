import java.util.Arrays;

public class MinAbsoluteDifferencePairs {


//    Min Absolute Difference Pairs
//    Given two arrays A and B of equal length n. Pair each element
//    of array A to an element in array B, such that sum S of absolute differences of all the pairs is minimum.

    public static void main(String[] args) {
        int A[] = {1, 2, 3};
        int B[] = {2, 1, 100};

        Arrays.sort(A);
        Arrays.sort(B);

        int minDiff = 0;
        for (int i = 0; i < A.length; i++) {

            minDiff += Math.abs(A[i] - B[i]);

        }

        System.out.println(minDiff);

    }
}
