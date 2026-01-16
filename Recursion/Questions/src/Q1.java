public class Q1 {


//   Question1: For a given integer array of size N.You  have to find all the occurrences(indices)of a given element(Key) and print them.Use a recursive function to solve this problem.

    public static void occ(int arr[], int key , int idx){

        if (idx== arr.length){
            return;
        }

        if (arr[idx]==key){
            System.out.print(idx+" ");
        }

        occ(arr,key,idx+1);

    }


    public static void main(String[] args) {

        int arr[] = {3, 2, 4, 5, 6, 2, 7, 2, 2};
        int key = 2;
        occ(arr,key,0);
        System.out.println("Hello world!");
    }
}