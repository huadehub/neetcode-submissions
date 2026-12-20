class Solution {
    public int maxProfit(int[] prices) {
        /* int l = 0 , r = 1;
        int maxP = 0;
        while(r < prices.length){
            if(prices[l] < prices[r]){
                int profit = prices[r] - prices[l];
                maxP = Math.max(maxP, profit);
            } else {
                l = r;
            }
            r++;
        }
        return maxP;
        */
        int minPrice = prices[0];
        int maxP = 0;
        for(int price : prices){
            minPrice = Math.min(price, minPrice);
            maxP = Math.max(maxP, price - minPrice);
        }
        return maxP;
    }
}
