import java.util.Arrays;
import java.util.Stack;

public class MaxAreaHistogram {
    public static int MaxArea(int arr[]) {


        int nsr[] = new int[arr.length];
        Stack<Integer> s = new Stack<>();

        for (int i = arr.length - 1; i >= 0; i--) {

            while (!s.empty() && arr[i] <= arr[s.peek()]) {
                s.pop();
            }

            if (s.isEmpty()) {
                nsr[i] = arr.length;


            } else {
                nsr[i] = s.peek();
            }
            s.push(i);
        }

        int nsl[] = new int[arr.length];
        s=new Stack<>();

        for (int i = 0; i < arr.length ; i++) {

            while (!s.isEmpty() && arr[i]<=arr[s.peek()]){

                s.pop();

            }

            if(s.isEmpty()){

                nsl[i]=-1;

            }
            else {

                nsl[i]=s.peek();

            }
            s.push(i);


        }
int MaxArea=Integer.MIN_VALUE;
        for (int i = 0; i < arr.length ; i++) {

            int width=nsr[i]-nsl[i]-1;
            int height=arr[i];

            int Area=height*width;

            MaxArea=Math.max(Area,MaxArea);


        }

        System.out.println(Arrays.toString(nsr));
        System.out.println(Arrays.toString(nsl));
        System.out.println("Max Area : "+MaxArea);
       return MaxArea;
    }


    public static void main(String[] args) {
        int arr[] = {2, 1, 5, 6, 2, 3};

MaxArea(arr);
      //  System.out.println(Arrays.toString(nextSmallerRight(arr)));


    }
}
