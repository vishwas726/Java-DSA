public class Operations {

    public static int get_ith_Bit(int n, int i) {
        int bitmask=1<<i;
        if ((n & bitmask) == 0) {
           return 0;

        } else return 1;

    }

    public static int set_ith_Bit(int n, int i) { //0 ko 1 karna
        int bitmask=1<<i;
       return n | bitmask;

    }

    public static int clear_ith_Bit(int n, int i) {
        int bitmask=~(1<<i); //111111
        return n & bitmask;


    }
    public static int clear_last_ith_Bits(int n, int i) {

       int bitmask = (~0) << i;//111111 can be 111000
       return n & bitmask;


    }
    public static int clear_in_range_Bits(int n, int i, int j) {
    int a=(~0)<<(j+1);
    int b=(1>>i)-1;
    int bitmask=a | b;
    return n & bitmask;

    }
    public static void main(String[] args) {
        System.out.println(get_ith_Bit(10,3));
        System.out.println(set_ith_Bit(10,2));
        System.out.println(clear_ith_Bit(10,1));
        System.out.println(clear_last_ith_Bits(15,2));

        System.out.println(clear_in_range_Bits(10,2,4));
    }
}
