import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class LonelyNumbers {

static Scanner sc=new Scanner(System.in);
    public static ArrayList<Integer> lonely(ArrayList<Integer>list){
        ArrayList<Integer>arr=new ArrayList<>();
        Collections.sort(list);
        int n= list.size()-1;
        for (int i = 0; i <list.size() ; i++) {

            if (i != 0 &&  (( list.get(i-1)==(list.get(i)-1)) || list.get(i)==list.get(i-1)  )) {

                continue;
            }
            if (i != n &&( list.get(i+1)==( list.get(i)+1)  || list.get(i)==list.get(i+1))) {

                continue;
            }

            arr.add(list.get(i));

        }
        return arr;
    }
    public static void main(String[] args) {

        ArrayList<Integer>list=new ArrayList<>();
        int n= sc.nextInt();
        for (int i = 0; i <n ; i++) {
            int num=sc.nextInt();
            list.add(num);
        }

        System.out.println(list);
        System.out.println(lonely(list));
    }
}
