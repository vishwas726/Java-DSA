import java.util.Scanner;

public class BinaryToDecimal {


    public static int binary(int a) {
        int pow = 0;
        int dec = 0;
        int ld;
        while (a > 0) {
            ld = a % 10;
            dec = dec + (ld * (int) Math.pow(2, pow));
            a = a / 10;
            pow++;
        }
        return dec;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter Any Binary Number : ");
        int n = sc.nextInt();



        System.out.print(STR."Decimal : \{binary(n)}");

    }


}
