import java.util.Arrays;
import java.util.Stack;

public class NextGreater {


    public static void main(String[] args) {
        int arr[] = {6, 8, 0, 1, 3};
        int nextGreater[] = new int[arr.length];
        Stack<Integer> s = new Stack<>();
//next greate from right
//        for (int i = arr.length - 1; i >= 0; i--) {
//
//
//            while (!s.isEmpty() && arr[s.peek()] <= arr[i]) {
//
//                s.pop();
//
//            }
//            if (s.isEmpty()) {
//
//                nextGreater[i] = -1;
//
//            } else {
//
//                nextGreater[i] = arr[s.peek()];
//
//            }
//            s.push(i);
//        }

        //next greater from left

//        for (int i = 0; i< arr.length; i++) {
//
//
//            while (!s.isEmpty() && arr[s.peek()] <= arr[i]) {
//
//                s.pop();
//
//            }
//            if (s.isEmpty()) {
//
//                nextGreater[i] = -1;
//
//            } else {
//
//                nextGreater[i] = arr[s.peek()];
//
//            }
//            s.push(i);
//        }


        //next smaller from right
//        for (int i = arr.length - 1; i >= 0; i--) {
//
//
//            while (!s.isEmpty() && arr[s.peek()] >= arr[i]) {
//
//                s.pop();
//
//            }
//            if (s.isEmpty()) {
//
//                nextGreater[i] = -1;
//
//            } else {
//
//                nextGreater[i] = arr[s.peek()];
//
//            }
//            s.push(i);
//        }

//next smaller from left

//
//        for (int i = 0; i < arr.length; i++) {
//
//
//            while (!s.isEmpty() && arr[s.peek()] >= arr[i]) {
//
//                s.pop();
//
//            }
//            if (s.isEmpty()) {
//
//                nextGreater[i] = -1;
//
//            } else {
//
//                nextGreater[i] = arr[s.peek()];
//
//            }
//            s.push(i);
//        }



        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(nextGreater));

    }
}
