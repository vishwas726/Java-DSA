import java.util.ArrayList;

public class ActivitySelection {




    public static void main(String[] args) {

        int start[]={1,3,0,5,8,5 };
        int end[]={2,4,6,7,9,9};
        //sorted by endtime

        int maxAct=0;

        ArrayList<Integer>list=new ArrayList<>(); //to store index
        list.add(0);
        maxAct=1;

        int lastend=end[0];

        for (int i = 1; i < end.length ; i++) {

        if (start[i]>=lastend){

            maxAct++;

            lastend=end[i];

            list.add(i);


        }


        }


        System.out.println("Maxt Activity : "+ maxAct);
        for (int i = 0; i <list.size() ; i++) {

            System.out.print("A" + list.get(i) +" ");

        }
    }
}
