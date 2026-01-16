import java.util.LinkedList;

public class Frameworks {


    public static void main(String[] args) {

        LinkedList<Integer> li =new LinkedList<>();

      //to add first
        li.addFirst(2); //build in
        li.addFirst(1);
        System.out.println(li);

        //to add last
        li.addLast(3);
        li.addLast(4);
        System.out.println(li);

       //to remove

       li.removeFirst();
        System.out.println(li);
       li.removeLast();
        System.out.println(li);

    }
}
