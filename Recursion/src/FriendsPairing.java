public class FriendsPairing {



    public static final int pair(int n){

        if (n == 1 || n==2 ) {
            return n;
        }
        //single
        int fnm1=pair(n-1);

        //pair
        int fnm2=pair(n-2);
        int ways=(n-1)* fnm2;  //a (b,c,d,e,f,g,h)

  int totways=fnm1+ways;
  return totways;

    }

    public static final int pairSimple(int n){

        if (n == 1 || n==2 ) {
            return n;
        }

return pairSimple(n-1)+ (n-1)*pairSimple(n-2);
    }
    public static void main(String[] args) {
        System.out.println(pairSimple(3));
    }
}
