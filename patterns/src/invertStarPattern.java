public class invertStarPattern {

        public static void main(String[] args) {
               int n=5;

//            for (int i = 1; i <n ; i++) {
//                for (int j =1; j <n-i+1 ; j++) {
//
//                    System.out.print("*");
//
//                }
//                System.out.println();
//            }
//n= 4
//**** line 1 star 4    : n-line+1
//***  line 2 star 3
//**   line 3 star 2
//*    line 4 star 1


            for (int i = 1; i <n ; i++) {
                for (int j=n;j>i;j--) {

                    System.out.print("*");
                }
                System.out.println();
            }

        }
}
