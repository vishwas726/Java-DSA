import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueueBasic {


    public static void main(String[] args) {

        PriorityQueue<Integer> p = new PriorityQueue<>(Comparator.reverseOrder());
        //     PriorityQueue<Integer> p=new PriorityQueue<>();

        //Tc to add and remove logn ;  Tc to peek o(1)


        p.add(5);
        p.add(3);
        p.add(2);
        p.add(4);
        p.add(1);
        while (!p.isEmpty()) {

            System.out.print(p.peek() + " ");
            p.remove();

        }


    }
}
