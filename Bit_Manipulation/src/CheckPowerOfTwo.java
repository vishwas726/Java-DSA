
//check if n is power of 2 or not
public class CheckPowerOfTwo {
    public static void power(int n) {

        if ((n&(n-1))==0) {
            System.out.println("Number is power of 2");
        }
        else  System.out.println("Number is not power of 2");
    }
        public static void main(String[] args) {
power(3);
    }

}
