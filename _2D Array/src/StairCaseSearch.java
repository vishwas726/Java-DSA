
//search in sorted 2D array

public class StairCaseSearch {

    public static boolean search(int arr[][], int key ) {
        int row=0;
        int col= arr.length-1;
        while (row<= arr.length && col>=0){

            if (arr[row][col]==key) {
                System.out.println("Found at : " + "("+row +","+col+")");
                return true;
            }
            else if(key<arr[row][col]){
                col--;

            } else if (key>col) {
                row++;
            }

        }
        System.out.println("KEy IS Not Found");
        return false;

    }

    public static boolean search2(int arr[][], int key ) {


    int row= arr.length-1;
    int col=0;
    while (row>=0 && col<= arr.length){

        if (arr[row][col]==key) {
            System.out.println("Found at : " + "("+row +","+col+")");
        return true;
        } else if (key>arr[row][col]) {
            col++;

        } else if (key<arr[row][col]) {
            row--;
        }

    }
        System.out.println("KEy IS Not Found");
        return false;
    }
    public static void main(String[] args) {


        int arr[][] = {
                {10, 20, 30, 40},
                {15, 25, 35, 45},
                {27, 29, 37, 48},
                {32, 33, 39, 50}
        };
        search2(arr,32);
    }
}