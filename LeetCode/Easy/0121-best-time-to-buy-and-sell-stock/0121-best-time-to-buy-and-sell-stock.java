class Solution {
    public int maxProfit(int[] prices) {
        int max = prices[0];
        int min = prices[0];
        int profit = min - max;
        for(int i = 1;i<prices.length;i++){
            min = Math.min(prices[i],min);
            profit = Math.max(prices[i]-min ,profit);
        }
        return profit;
    }
}