import java.util.Scanner;

public class PrintPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Any Number : ");
        int getn = sc.nextInt();

        for (int num = 2; num <= getn; num++) {
            boolean prime = true;

            for (int i = 2; i < num; i++) {
                if (num % i == 0) {

                    prime = false;
                    break;

                }


            }
            if (prime) {
//                System.out.println(num + " is a Prime Number");
                System.out.println(num);

            }
//            else {
//                System.out.println(num + " is Not a Prime Number");
//
//            }
        }
    }
}
