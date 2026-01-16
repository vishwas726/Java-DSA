public class FastExponentiation {


    public static void expo(int a , int n) { //a^n
    int ans=1;
    while(n>0){

        if ((n&1) != 0) {
            ans=ans*a;


        }
        n=n>>1;
        a=a*a;
    }
        System.out.println(ans);
    }

    public static void main(String[] args) {
expo(2,4);
    }
}
