import java.util.*;

public class ActivitySelectionNotSortedEnd {
    public static void main(String[] args) {

//        int start[]={1,3,0,5,8,5};
//        int end[]  ={2,4,6,7,9,9};

        int start[] = {0, 1, 3, 5, 5, 8};
        int end[] =   {6, 2, 4, 7, 9, 9};

//    | index 0 | start | end |     ,,,,,/Thats how 2D array will store values
//    | index 1 | start | end |
//    | index 2 | start | end |
//    | index 3 | start | end |
//    | index 4 | start | end |

        int activity[][] = new int[start.length][3];
        for (int i = 0; i < start.length; i++) {

            activity[i][0] = i;
            activity[i][1] = start[i];
            activity[i][2] = end[i];

        }
        int maxAct = 0;
        Arrays.sort(activity, Comparator.comparingDouble(o -> o[2]));
        ArrayList<Integer> list = new ArrayList<>();
        list.add(activity[0][0]);
        maxAct = 1;

        int lastend = activity[0][2];
        for (int i = 1; i < activity.length; i++) {

            if (activity[i][1] >= lastend) {

                maxAct++;
                list.add(activity[i][0]);

                lastend = activity[i][2];
            }

        }


        System.out.println("Maxt Activity : " + maxAct);
        for (int i = 0; i < list.size(); i++) {

            System.out.print("A" + list.get(i) + " ");

        }


    }
}
