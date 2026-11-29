
class Solution {
    public int maxProfit(int[] prices, int fee) {
        int cash = 0;
        int hold = -prices[0];

        for (int i = 1; i < prices.length; i++) {
            int prevCash = cash;
            int prevHold = hold;

            // Sell the stock or continue without holding
            cash = Math.max(prevCash, prevHold + prices[i] - fee);

            // Buy the stock or continue holding
            hold = Math.max(prevHold, prevCash - prices[i]);
        }

        return cash;
    }
}
