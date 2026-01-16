public class PrintSubArrays {
    public static void SubArray(int[] arr) {
        int totalsubarray = 0;
        for (int i = 0; i < arr.length; i++) {

            for (int j = i; j < arr.length; j++) {

                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");


                }
                totalsubarray++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total SubArrays : " + totalsubarray);

    }

    public static void main(String[] args) {
        int[] num = {1, 2, 3, 4, 5, 6};
        SubArray(num);

    }
}
