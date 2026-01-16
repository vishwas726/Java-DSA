import java.util.*;

public class BinomialMath {
    static Scanner sc = new Scanner(System.in);

    public static int fact(int a) {
        if (a == 1) {
            return 1;

        } else
        {
            int fact = 1;
            for (int i = 1; i <= a; i++) {
                fact = fact * i;


            }
            return fact;
        }
    }

//    public static void input() {
//        System.out.print("Enter Value Of N : ");
//        int n = sc.nextInt();
//
//        System.out.print("Enter Value Of R : ");
//        int r = sc.nextInt();
//
//
//    }


    public static void main(String[] args) {
        System.out.print("Enter Value Of N : ");
        int n = sc.nextInt();

        System.out.print("Enter Value Of R : ");
        int r = sc.nextInt();

        int sub=fact(n-r);

        n = fact(n);
        r=fact(r);

        int c=n/(r*sub);
        System.out.println(" C : " + c);




    }
}
