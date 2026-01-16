import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {

        ArrayList<Integer> list =new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);


        System.out.println(list);

        int ele=list.get(1);
        System.out.println(ele);


        //remove intdex value
        list.remove(2);

        System.out.println(list);

        //set
        list.set(0,10);
        System.out.println(list);

        //check contains
        System.out.println(list.contains(10));
        System.out.println(list.contains(100));

        list.add(0,20); //add at particular index
        System.out.println(list);//doesnt remove just add


        //size of AL
        System.out.println(list.size());
        System.out.println("-----------------------------------");
        for (int i = 0; i < list.size() ; i++) {

            System.out.print(list.get(i)+" ");



        }
        System.out.println();
        //print revese array
        for (int i = list.size()-1; i>=0  ; i--) {

            System.out.print(list.get(i)+" ");



        }
        System.out.println();
        //find max

        int max=Integer.MAX_VALUE;

        for (int i = 0; i <list.size() ; i++) {
            max=Math.max(max, list.get(i));
        }
        System.out.println("Max : "+max);
    }
    //To sort ArrayList

}