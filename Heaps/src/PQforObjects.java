import java.util.Comparator;
import java.util.PriorityQueue;

public class PQforObjects {

    public static class Students implements Comparable<Students> {

        String name;
        int rank;

        Students(String name, int rank) {

            this.rank = rank;
            this.name = name;
        }

        @Override
        public int compareTo(Students s2) {

            return this.rank - s2.rank;
            //   return s2.rank-this.rank;  to Reverse store

        }


    }


    public static void main(String[] args) {
        PriorityQueue<Students> pq = new PriorityQueue<>();

        pq.add(new Students("Vishwas", 1));
        pq.add(new Students("aves", 1000));
        pq.add(new Students("Prakruti", 2));
        pq.add(new Students("aniya", 10));


        while (!pq.isEmpty()) {
            System.out.print(pq.peek().name + " ");
            System.out.print(pq.peek().rank + " ");
            System.out.println();
            pq.remove();

        }
    }
}
