public class Q2 {

//    You are given a number (eg -  2019), convert it into a String of english like“two zero one nine”.  Use a recursive function to solve this problem.
//    NOTE - The digits of the number will only beinthe range 0-9 and the lastdigit of anumber can’t be 0.

    public static void dig(int n) {
      String digits[]={"zero","one","two","three","four","five","six","seven","eight","nine"};


      if (n==0){
          return;
      }
      int ld=n%10;

      dig(n/10);

        System.out.print(digits[ld]+" ");

    }



    public static void main(String[] args) {
       dig(2945);
    }


}
