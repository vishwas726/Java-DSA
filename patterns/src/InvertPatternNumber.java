public class InvertPatternNumber {

        public static void main(String[] args) {

        int n=50;
//            for (int i =1; i <= n; i++) {
//                for (int j = n; j >=i ; j--) {
//                    System.out.print(j);
//
//
//
//                }
//                System.out.println();
//            }


            for (int i = 1; i <=n ; i++) {
                for (int j = 1; j <=n-i+1; j++) {
                    System.out.print(j);

                }

                System.out.println();
            }
        }
}
