import java.util.ArrayList;
import java.util.Collections;

public class Sorting {

    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(4);
        list.add(1);
        list.add(3);
        list.add(2);
        System.out.println(list);
        Collections.sort(list);//accending order
        System.out.println(list);

        Collections.sort(list,Collections.reverseOrder());//reverse Order sort
        System.out.println(list);
    }
}
