public class ArrayAsFunctionArgument {

    public static void change(int num[]) {  //array is call by reference
        for (int i = 0; i < num.length; i++) {

            num[i] += 1;

        }


    }

    public static void main(String[] args) {
        int num[] = {10, 20, 30, 40, 50};
        for (int i = 0; i < num.length ; i++) {
            System.out.print(" " +num[i]);

        }
        System.out.println();
        change(num);
        for (int i = 0; i < num.length ; i++) {
            System.out.print(" " +num[i]);

        }

    }

}
