class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int lowestPrice = prices[0];

        int i = 0;
        while (i < prices.length) {
            if (prices[i] < lowestPrice) {
                lowestPrice = prices[i];
            } else if (prices[i] - lowestPrice > maxProfit) {
                maxProfit = prices[i] - lowestPrice;
            }
            i++;
        }
        return maxProfit;
    }
}