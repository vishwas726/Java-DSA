import java.util.ArrayList;

public class MultiDimensional {

    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>>MainList=new ArrayList<>();
        ArrayList<Integer>list1=new ArrayList<>();
        ArrayList<Integer>list2=new ArrayList<>();
        list1.add(1); list1.add(2);

        list2.add(3); list2.add(4);

        MainList.add(list1);
        MainList.add(list2);

        for (int i = 0; i <MainList.size() ; i++) {

            ArrayList<Integer>curr= MainList.get(i);
            for (int j = 0; j <curr.size() ; j++) {
                System.out.print(curr.get(j) +" ");
            }

            System.out.println();

        }
        System.out.println(MainList);

        ArrayList<ArrayList<Integer>>table=new ArrayList<>();

        ArrayList<Integer>t1=new ArrayList<>();
        ArrayList<Integer>t2=new ArrayList<>();
        ArrayList<Integer>t3=new ArrayList<>();

        for (int i = 1; i <=5 ; i++) {

            t1.add(i*1);
            t2.add(i*2);
            t3.add(i*3);
        }
        table.add(t1);
        table.add(t2);
        table.add(t3);
        System.out.println(table);

t1.remove(4);
        for (int i = 0; i < table.size() ; i++) {

            ArrayList<Integer>curr=table.get(i);

            for (int j = 0; j < curr.size() ; j++) {

                System.out.print(curr.get(j) +" ");

            }
            System.out.println();
        }


    }




}
