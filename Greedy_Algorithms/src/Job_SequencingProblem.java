import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Job_SequencingProblem {
//Given an array of jobs where every job has a deadline and profit if the job is
// finished before the deadline. It is also given that every job takes a single unit of time, so the
// minimum possible deadline for any job is 1. Maximize the total profit if only one job can be scheduled at a time.
    static  class Job{

int deadline;
        int profit;
        int id;

Job(int i,int d,int p){
    deadline=d;
    id=i;
    profit=p;


}
    }
    //Job A = 4.2
    //Job B = 1.1
    //Job C = 1.4
    //Job D = 1.3

    public static void main(String[] args) {

        int JobInfo[][]={{4,2},{1,1},{1,4},{1,3}};

        ArrayList<Job>jobs=new ArrayList<>();

        for (int i = 0; i <JobInfo.length ; i++) {

            jobs.add(new Job(i,JobInfo[i][0],JobInfo[i][1]));

        }
// Collections.sort(jobs, (obj1,obj2) -> obj1.profit-obj2.profit);//acendibing order
        Collections.sort(jobs, (obj1,obj2) -> obj2.profit-obj1.profit);//decendibing order

        int time=0;
ArrayList<Integer>seq=new ArrayList<>();
        for (int i = 0; i <JobInfo.length ; i++) {

            Job curr=jobs.get(i);

            if (curr.deadline>time){
                seq.add(curr.id);
                time++;

            }


        }
        System.out.println(seq);
        System.out.println("Max job  : "+ seq.size());





    }
}
