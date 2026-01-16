public class DiagonalSum {
    public static void sum(int arr[][]) { //O(n^2)

        int sum=0;
        for (int i = 0; i < arr.length ; i++) {
            for (int j = 0; j < arr[0].length ; j++) {
                if (i == j) {
                    sum+=arr[i][j];


                }
                if (i+j == arr.length-1) {
                    sum+=arr[i][j];

                }
            }
        }
        System.out.println(sum);

    }

    public static void sumoptimized(int arr[][]) { //O(n)
        int sum=0;
        for (int i = 0; i < arr.length ; i++) {
           //For primary diagonal
            sum+=arr[i][i];

            //For secondary diagonal
            if (i != arr.length-1-i) {        //if i!=j
                sum+=arr[i][arr.length-1-i];//i+j==arr.length

            }
        }
        System.out.println("sum : " +sum);
    }


    public static void main(String[] args) {

        int arr[][]={{1,2,3,4} ,
                {5,6,7,8},
                {9,10,11,12},
                {13,14,15,16}};
           sum(arr);
    }
}
