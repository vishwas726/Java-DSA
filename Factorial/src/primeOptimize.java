public class primeOptimize {

    public static boolean prime(int a){

        for (int i = 2; i <=Math.sqrt(a) ; i++) {
            if(a%i==0){
                return false;
            }

        }
        return true;
    }
        public static void main(String[] args) {

            System.out.println(prime(2));
        }
}
