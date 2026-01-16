public class BinarySearch {

    public static int search(int arr[], int k) {
        int start = 0, end = arr.length - 1;
        while (start <= end) {
            int mid = (start + end) / 2;

            if (arr[mid] == k) {
                return mid;
            }
            if (arr[mid] > k) {
                end = mid - 1;

            } else {
                start = mid + 1;

            }

        }

        return -1;

    }

    public static void main(String[] args) {

        int num[] = {10, 20, 30, 40, 50, 80, 90};
        int key=30;

        int index = search(num, key);



        System.out.println("Key index is is : "+index);
    }
}
