public class MaxArraySumOptimized {

    public static int kadanes(int[] arr) {

        int cs = 0;
        int ms = Integer.MIN_VALUE;
        int ms2 = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {

            cs = cs + arr[i];

            if (cs < 0) {
                cs = 0;
            }


            ms = Math.max(ms, cs);

           ms2=Math.max(ms2,arr[i]);


        }
        if (ms ==0 ) {

            return ms2;
        }

        return ms;
    }

    public static void main(String[] args) {

        int price[] = {-7, -1, 5, 3, -6, -4};

        System.out.println(kadanes(price));


    }
}
