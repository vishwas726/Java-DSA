import java.util.ArrayList;

//bruteforce
public class PairSum {

    public static final void pair(ArrayList<Integer>arr, int target){

        for (int i = 0; i < arr.size() ; i++) {
            for (int j = i+1; j < arr.size() ; j++) {

                if(arr.get(i) + arr.get(j)==target){
                    System.out.println(arr.get(i)+" "+arr.get(j));
                    return;
                }

            }
        }
        System.out.println("No pair");

    }

    public static void main(String[] args) {
        ArrayList<Integer> list =new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        pair(list,5);
    }
}
