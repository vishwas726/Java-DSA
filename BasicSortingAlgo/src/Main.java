import java.util.Arrays;
import java.util.Collections;

public class Main {
    public static void BubbleSort(int arr[]) {
        for (int turn = 0; turn < arr.length - 1; turn++) {
            for (int i = 0; i < arr.length - 1 - turn; i++) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }
            }
        }
    }

    public static void SelectionSort(int arr[]) {

        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    min = j;
                }

            }
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }

    }

    public static void insertionSort(int arr[]) {
        for (int i = 1; i < arr.length; i++) {
            int curr = arr[i];
            int prev = i - 1;

            while (prev >= 0 && arr[prev] > curr) {
                arr[prev + 1] = arr[prev];
                prev--;

            }
            arr[prev + 1] = curr;
        }


    }
    public static void countingSort(int arr[]) {
        int largest=Integer.MIN_VALUE;
        for (int i = 0; i < arr.length ; i++) {
          largest=Math.max(largest,arr[i]);
        }



        int count[]=new int[largest+1];
        for (int i = 0; i < arr.length ; i++) {
            count[arr[i]]++;

        }
        int j=0;
        for (int i = 0; i < count.length ; i++) {
            while (count[i]>0){
                arr[j]=i;
                j++;
                count[i]--;
            }

        }

    }


    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

    }

    public static void main(String[] args) {
        int arr[] = {9, 8, 7, 6, 5, 4, 3, 2, 1};
//       BubbleSort(arr);         //O(n^2)
//        SelectionSort(arr);     //O(n^2)
//        insertionSort(arr);     //O(n^2)
//        Arrays.sort(arr); //time O(n logn)
//     Arrays.sort(arr,0,5); //time O(n logn)


//        Integer k[]={7,46,32,46,32,45};
//        Arrays.sort(k,Collections.reverseOrder()); //time O(n logn)
//        for (int i = 0; i < k.length; i++) {
//            System.out.print(k[i] + " ");
//        }
countingSort(arr);

        printArr(arr);
    }
}