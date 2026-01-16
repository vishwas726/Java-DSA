import java.util.Arrays;
import java.util.Scanner;

public class MoveAllZeroToEnd {

    public static void move(int arr[]) {
        int index = 0;
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }

        }
        while (index < arr.length) {

            arr[index] = 0;
            index++;
        }

    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Size of Array : ");
        int n = sc.nextInt();

        System.out.println();
        int arr[] = new int[n];

        System.out.println("Enter Arrays Values : ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }


        System.out.println("Before : ");
        System.out.println(Arrays.toString(arr));

        move(arr);
        System.out.println("After : ");
        System.out.println(Arrays.toString(arr));

    }
}
