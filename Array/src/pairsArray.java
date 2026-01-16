public class pairsArray {


    public static void pair(int arr[]){
        int totalpairs=0;

        for (int i = 0; i < arr.length ; i++) {
            int curr=arr[i];
            for (int j = i+1; j < arr.length ; j++) {
                System.out.print("(" + curr +","+arr[j]+ ") ");
                totalpairs++;
            }
            System.out.println();
        }
        System.out.println("Total Pairs : "+ totalpairs);
    }
    public static void totalpair(int arr[]){
        int n= arr.length-1;  //6
        int total=0;
//        while (n>0){
//            total+=n;
//            n--;
//
//        }


        for (int i = 1; i <=n ; i++) {

            total+=i;
        }

        System.out.println(total);
    }

        public static void main(String[] args) {

            int num[] = {1,2,3,4,5,6};
            pair(num);
            totalpair(num);

        }
}
