class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int maxProfit = 0;
        int left = 0;
        int right = 1;

        while(right<prices.length && left<prices.length-1){

            profit = prices[right] - prices[left];
            if(maxProfit< profit){
                maxProfit = profit;
            }

            if(prices[right]<prices[left]){
                left = right;
            }
            right++;

        }
        return maxProfit;

        
    }
}
