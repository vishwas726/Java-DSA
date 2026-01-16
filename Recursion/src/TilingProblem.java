public class TilingProblem {

public static int tiling(int n){

//base
    if (n == 0 || n==1) {
        return 1;

    }

    //vertical
    int fnm1=tiling(n-1);


    //Horizantal
    int fnm2=tiling(n-2);

    int ways=fnm1+fnm2;
    return ways;




}

    public static void main(String[] args) {


        System.out.println(tiling(4));

    }


}
