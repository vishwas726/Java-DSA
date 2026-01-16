public class Optimized_X_powerOf_N {


    public static final int power(int x, int n){

        if (n == 0) {
            return 1;
        }

        int halfp = power(x,n/2 );
        int sq = halfp * halfp;

        if (n%2 != 0) {
            sq = x * sq;
        }

        return sq;

    }

    public static void main(String[] args) {

    }


}
