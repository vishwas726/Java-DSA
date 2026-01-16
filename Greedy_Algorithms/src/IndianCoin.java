import java.util.ArrayList;

public class IndianCoin {

    //We are given an infinite supply of denominations [1, 2, 5, 10, 20, 50, 100, 500, 2000).
    //Find min no. of coins/notes to make change for a value V.
    public static void main(String[] args) {
        int coins[] = {1, 2, 5, 10, 20, 50, 100, 500, 2000};

        int v = 590;

        int chainge = 0;

        ArrayList<Integer> list = new ArrayList<>();
        for (int i = coins.length-1; i >= 0; i--) {

            if (v >= coins[i]) {

                while (v >= coins[i]) {

                    v = v - coins[i];
                    chainge++;
                    list.add(coins[i]);
                }

            }


        }
        System.out.println(" Total Notes : "+chainge);
        System.out.println( "Change: " + list);


    }
}
