import java.util.*;

public class FractionalKnapsack {
//    Given the weights and values of N items, put these items in a knapsack of capacity W to get
//    the maximum total value in the knapsack.

//    value = [60, 100, 120]
//    weight = [10, 20, 30]
//    ans = 240
//    W = 50

    public static void main(String[] args) {

        int value[] = {60, 100, 120};
        int weight[] = {10, 20, 30};
        int w = 50;
        double ratio[][] = new double[value.length][2];

        for (int i = 0; i < value.length; i++) {

            ratio[i][0] = i;
            ratio[i][1] = value[i] / (double) weight[i];

        }

        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));
        //sorted in accending order
        int capacity = w;

        int n = ratio.length;
        double finalValue = 0;
        for (int i = n - 1; 0 <= i; i--) {
            int idx = (int) ratio[i][0];
            if (weight[idx] <= capacity) {

                finalValue += value[idx];
                capacity -= weight[idx];

            } else {

                finalValue += ratio[i][1] * capacity;
                capacity = 0;
                break;

            }


        }
        System.out.println("Max profit : " + finalValue);


    }
}
