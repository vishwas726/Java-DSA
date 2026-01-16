public class EvenOdd {

    public static void check(int n) {
        int bitmask=1;
        if ((n & bitmask)==0) {
            System.out.println("number IS Even");
        }
        else {
            System.out.println("number IS odd");

        }
    }
    public static void main(String[] args) {



        check(2);
        check(3);
        check(4);
    }
}