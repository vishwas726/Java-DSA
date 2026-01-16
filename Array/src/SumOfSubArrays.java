public class SumOfSubArrays {
    public static void SubArray(int[] arr) {
        int totalsubarray = 0;
        int large = Integer.MIN_VALUE;
        int small=Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {

            for (int j = i; j < arr.length; j++) {
                int sum=0;
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                    sum+=arr[k];

                }
                totalsubarray++;


                if (large < sum) {
                    large=sum;

                }

                if (small > sum) {
                    small=sum;
                }
                System.out.print("   sum : "+ sum);
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total SubArrays : " + totalsubarray);
        System.out.println(" small sum : " + small);
        System.out.println(" large sum : " + large);


    }

    public static void main(String[] args) {
        int[] num = {1, 2, 3, 4, 5, 6};
        SubArray(num);

    }
}
