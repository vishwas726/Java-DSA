import java.util.Scanner;

public class pallidrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        int rev=0;
         int tem=num;
        while(num>0){
            int lastdigit=num%10;
            num/=10;

            rev=rev*10+lastdigit;

        }
        if (rev==tem){
            System.out.println("Number Is Pallidrome");
        }
        else {
            System.out.println("Number Is Not Pallidrome");

        }
        System.out.println(rev);

    }
}
