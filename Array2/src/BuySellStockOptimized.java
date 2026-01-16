public class BuySellStockOptimized {



        public static int maxProfit(int[] prices) {
            int buy=Integer.MAX_VALUE;
            int sell=0;
            int profit=0;
            for(int i=0;i<prices.length;i++)
            {
                if(prices[i]<buy)
                    buy=prices[i];
                sell=prices[i]-buy;

                if(sell>profit) {
                    profit = sell;
                }
            }
            System.out.println(profit);
            return profit;
        }


            public static void main(String[] args) {

                int price[] = {7, 1, 5, 3, 6, 4};
                maxProfit(price);
            }
    }

