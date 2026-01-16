import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class BasicHeapCreate {

    public static class Heap {
        ArrayList<Integer> arr = new ArrayList<>();

        public void add(int data) {

            arr.add(data);

            int x = arr.size() - 1;//-1-1  child
            int par = (x - 1) / 2;  //x index ka parent dhundna hai
            while (arr.get(x) < arr.get(par)) {

                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);

                x=par; //child ko parent
                par=(x-1)/2; // find parent

            }


        }

        public int remove(){

         //swap first and last
            int temp= arr.get(0);
            arr.set(0, arr.get(arr.size()-1));
            arr.set(arr.size()-1, temp);

            //delete last
            arr.remove(arr.size()-1);

            //heapify
            heapify(0);

            return temp;




        }

        public void heapify(int i){
            int left=(2*i)+1;
            int right=(2*i)+2;

            int min=i;


            if (left<arr.size() && arr.get(left)<arr.get(min)){

                min=left;

            }
            if (right<arr.size() && arr.get(right)<arr.get(min)){

                          min=right;

            }

            if(min !=i){

                int temp=arr.get(min);
                arr.set(min, arr.get(i));
                arr.set(i,temp);

                heapify(min);

            }




        }
        public int peek(){

            return arr.get(0);
        }

        public boolean isEmpty(){

            return arr.size()==0;

        }




    }

    public static void main(String[] args) {

        Heap h=new Heap();
        h.add(10);
        h.add(9);
        h.add(2);
        h.add(20);
        h.add(4);

        while (!h.isEmpty()){


            System.out.print(h.peek()+" ");
            h.remove();
        }

    }
}
