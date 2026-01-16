public class BuySellStock {

    public static int stock(int price[]) {

        int MaxProfit = 0;
        int Buyprice = Integer.MAX_VALUE;
        for (int i = 0; i < price.length; i++) {
            if (Buyprice < price[i]) {

                int profit = price[i] - Buyprice;
                MaxProfit = Math.max(MaxProfit, profit);
            } else {
                Buyprice = price[i];
            }
        }
        System.out.println(MaxProfit);

        return MaxProfit;
    }


    public static void main(String[] args) {

        int price[] = {7, 2, 5, 3, 6, 4};
        stock(price);
    }


}
