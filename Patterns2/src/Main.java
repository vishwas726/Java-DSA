public class Main {


    public static void rectangle(int row, int col) {
        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <= col; j++) {
                if (j == 1 || i == 1 || i == row || j == col) {
                    System.out.print("*");

                } else {
                    System.out.print(" ");
                }

            }
            System.out.println();

        }

    }

    public static void invertHalfPyramid(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {

                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");

            }
            System.out.println();
        }
    }

    public static void invertHalfPyramidNumbers(int n) {
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print(j);

            }
            System.out.println();
        }
    }

    public static void floydsTringal(int n) {
        int a = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {

                System.out.print(a);
                a++;
            }
            System.out.println();
        }
    }

    public static void tringal_01(int n) {
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                if ((col + row) % 2 == 0) {
                    System.out.print("1");

                } else {
                    System.out.print("0");
                }

            }
            System.out.println();
        }
    }

    public static void butterfly(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {

                System.out.print("*");

            }

            for (int j = 1; j <= (n - i) * 2; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");

            }
            System.out.println();
        }
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {

                System.out.print("*");

            }

            for (int j = 1; j <= (n - i) * 2; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");

            }
            System.out.println();
        }
    }

    public static void solidRhambus(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");


            }
            for (int j = 1; j <= n; j++) {
                System.out.print("*");

            }
            System.out.println();

        }
    }

    public static void HollowRhambus(int n) {
        for (int i = 1; i <= n; i++) {


            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");

            }
            for (int j = 1; j <= n; j++) {
                if (j == 1 || i == 1 || i == n || j == n) {
                    System.out.print("*");

                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void diamond123(int n) {

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");

            }
            for (int j = 1; j <= i; j++) {
                System.out.print(" *");

            }
            System.out.println();
        }
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");

            }
            for (int j = 1; j <= i; j++) {
                System.out.print(" *");

            }
            System.out.println();
        }
    }

    public static void diamond(int n) {

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");

            }
            for (int j = 1; j <= (2 * i) - 1; j++) {
                System.out.print("*");

            }
            System.out.println();
        }
        for (int i = n; i >= 1; i--) {

            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");

            }
            for (int j = 1; j <= (2 * i) - 1; j++) {
                System.out.print("*");

            }
            System.out.println();
        }
    }

    public static void PALINDROMICPattern(int n) {
        for (int i = 1; i <= n; i++) {

            for (int j = n - i; j > 0; j--) {
                System.out.print(" ");
            }
            for (int j = i; j > 0; j--) {
                System.out.print(j);
            }
            for (int k = 2; k <= i; k++) {

                System.out.print(k);

            }
            System.out.println();
        }
    }

    public static void NumberPyramid(int n) {

        for (int i = 1; i <= n; i++) {
            for (int k = 1; k <= n - i; k++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(" " + i);
            }
            System.out.println();
        }

    }

    public static void q1(int n) {
        int s = 1, e = n;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(" ");
            }
            for (int j = s; j <= e; j++) {
                System.out.print(j);

            }
            s++;
            e--;
            System.out.println();

        }


        for (int i = 1; i <= n; i++) {
            s--;
            e++;
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = s; j <= e; j++) {
                System.out.print(j);

            }

            System.out.println();

        }


    }

    public static void main(String[] args) {

        rectangle(4, 20);
        System.out.println("_______________________________________________________________________");
        invertHalfPyramid(6);
        System.out.println("_______________________________________________________________________");

        invertHalfPyramidNumbers(6);
        System.out.println("_______________________________________________________________________");

        floydsTringal(6);
        System.out.println("_______________________________________________________________________");

        tringal_01(10);
        System.out.println("_______________________________________________________________________");
        butterfly(5);
        System.out.println("_______________________________________________________________________");
        solidRhambus(6);
        System.out.println("_______________________________________________________________________");
        HollowRhambus(6);
        System.out.println("_______________________________________________________________________");
        diamond123(5);
        System.out.println("_______________________________________________________________________");
        diamond(7);
        System.out.println("_______________________________________________________________________");
        NumberPyramid(5);
        System.out.println("_______________________________________________________________________");
        PALINDROMICPattern(5);
        System.out.println("_______________________________________________________________________");
        q1(5);
        System.out.println("_______________________________________________________________________");

    }
}