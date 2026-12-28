class Solution {
    public int maxProfit(int[] prices) {
        int min = prices[0];
        int currMax = Integer.MIN_VALUE; 
        for (int i =0;i<prices.length;i++){
            min = Math.min(min,prices[i]);
            currMax = Math.max(currMax,prices[i] - min);
        }

        if(currMax <= 0){
            return 0;
        }
        return currMax;
    }
}
