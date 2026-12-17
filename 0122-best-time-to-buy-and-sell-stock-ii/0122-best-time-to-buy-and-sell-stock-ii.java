class Solution {
    public int maxProfit(int[] prices) {
        int min = prices[0];
        boolean hold = false;
        int profit = 0;
        int sum = 0;
        
        for(int i = 1 ;i<prices.length;i++)
        {
            if (prices[i] > prices[i-1]) {
                profit = prices[i] - min;
                
                hold = true;
            }
            else
            {
                min = prices[i];
                hold = false;
            }
            
            if(hold == false){
                sum += profit;
                profit = 0;
            }
        }
        
        if(hold == true) sum += profit;
        
        return sum;
    }
}