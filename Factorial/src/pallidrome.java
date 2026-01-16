import java.util.Scanner;

public class pallidrome {

    public static boolean palli(int n){
        int temp=n;

       int rev=0;
        while (temp>0){
            int ld=temp%10;
            rev= (rev*10)+ld;
            temp=temp/10;

        }

        return rev == n;
    }
        public static void main(String[] args) {
            Scanner sc =new Scanner(System.in);

            System.out.println("Enter Any Number : ");
            int n=sc.nextInt();

            if(palli(n)){
                System.out.println("Number is Pallidrome");

            }
            else {
                System.out.println("Number is not Pallidrome");

            }

        }

}
