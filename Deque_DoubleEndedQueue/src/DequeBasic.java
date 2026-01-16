import java.util.Deque;
import java.util.LinkedList;

public class DequeBasic {
    public static void main(String[] args) {


        Deque<Integer>deque=new LinkedList<>();

        deque.addFirst(1);
        deque.addLast(2);
        System.out.println(deque);
        deque.removeFirst();

        System.out.println(deque);

        deque.addLast(100);
        System.out.println(deque);
        deque.removeLast();
        System.out.println(deque);

        deque.addFirst(1);
        deque.addLast(3);
        System.out.println(deque);


        System.out.println(  "First el : " + deque.getFirst());
        System.out.println("Last el : "+ deque.getLast());

        System.out.println("--------------------------------------");
    }
}