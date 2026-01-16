import java.util.Arrays;

public class LenearSearch {
    public static int largest(int num[]) {
        int large = Integer.MIN_VALUE; //Works As +Infinite means largest
        for (int i = 0; i < num.length; i++) {
            if (large < num[i]) {
                large = num[i];
            }
        }
        return large;
    }

    public static int smallest(int num[]) {
        int small = Integer.MAX_VALUE; //Works As -Infinite means smallest
        for (int i = 0; i < num.length; i++) {
            if (small > num[i]) {
                small = num[i];
            }
        }
        return small;
    }

    public static boolean LenearSearch1(int num[], int k) {
        for (int i = 0; i < num.length; i++) {
            if (num[i] == k) {
                return true;

            }

        }
        return false;
    }


    public static void main(String[] args) {
        int arr[] = new int[11];
        for (int i = 1; i < arr.length; i++) {

            arr[i] = i * 2;

        }
        System.out.println(LenearSearch1(arr, 8));
        int x[] = {12, 33400000, 5, 5, 788, 9900, 5, 4, 32, 21111, 1223, 55, 43, 3};
        System.out.println(largest(x));
        System.out.println(smallest(x));
        System.out.println(Arrays.toString(x));

    }


}
