class Solution {
    public int maxProfit(int[] prices) {
        int min = Integer.MAX_VALUE;
        int max = 0;
        
        for(int p : prices)
        {
            min = Math.min(p,min);
            
            int profit = p-min;
            
            max = Math.max(profit,max);
        }
        
        return max;
    }
}