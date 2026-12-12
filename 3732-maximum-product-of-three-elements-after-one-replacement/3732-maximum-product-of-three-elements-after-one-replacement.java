class Solution {
    public long maxProduct(int[] nums) {
        long m1 = 0;
        long m2 = 0;
        
        for(int i = 0; i<nums.length; i++){
            long n = Math.abs((long)nums[i]);
            
            if(n > m1)
            {
                m2 = m1;
                m1 = n;
            }
            else if(n>m2)
            {
                m2 = n;
            }
        }
        
        return m1*m2*100000L;
    }
}