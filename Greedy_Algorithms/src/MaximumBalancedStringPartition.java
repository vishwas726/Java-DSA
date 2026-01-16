public class MaximumBalancedStringPartition {


//    We have balanced string str of size N with an equal number of L and R, the task is to find a maximum number X,
//    such that a given string can be partitioned into X balanced substring.
//    A string is called to be balanced if the number of 'L's in the string equals the number of 'R's.

    public static void main(String[] args) {
        String s="LRRRRLLRLLRL";
int Lcount=0;
int Rcount=0;

int total=0;
        for (int i = 0; i <s.length() ; i++) {

            if(s.charAt(i)=='L'){

                Lcount++;
            }
            else {

                Rcount++;
            }
            if (Lcount==Rcount){

                total++;
            }
        }
        System.out.println("Total String Can Be Created : " + total);

    }

}
