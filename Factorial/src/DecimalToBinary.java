public class DecimalToBinary {

    public static int dec(int n){
       int rem;
      int bin=0;
      int pow=0;
        while(n>0){
          rem=n%2;
          n=n/2;
          bin=bin + ( rem*(int)Math.pow(10,pow) );
          pow++;

        }
        return bin;
    }

        public static void main(String[] args) {
            System.out.println(dec(11));

        }
}
