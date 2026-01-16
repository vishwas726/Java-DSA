import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Reverse_K_Elements_InString {


    static void reverseK(Queue<Integer> q, int k) {
        Stack<Integer> s = new Stack<>();
        int n=q.size()-k;

        while (k > 0) {


            s.push(q.remove());
            k--;

        }

        while (!s.isEmpty()) {

            q.add(s.pop());

        }

while (n>0){

    q.add(q.remove());
    n--;

}

    }


    public static void main(String[] args) {


        Queue<Integer> q = new LinkedList<>();

        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        reverseK(q,3); //pehle 3 elements reverse hogaye

        while (!q.isEmpty()){

            System.out.print(q.peek()+" ");
            q.remove();

        }
    }


}
