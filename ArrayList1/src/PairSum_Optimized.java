import java.util.ArrayList;

public class PairSum_Optimized {


    public static final void pair(ArrayList<Integer> arr, int target) {

        int left = 0;
        int right = arr.size() - 1;

        while (left < right) {

            if (arr.get(left) + arr.get(right) == target) {
                System.out.println(arr.get(left) + " " + arr.get(right));
                return;
            } else if (arr.get(left) + arr.get(right) > target) {
                right--;
            } else {
                left++;
            }
        }
        System.out.println("No Pair");

    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        pair(list, 5);
    }
}
