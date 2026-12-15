class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] res = new int[2];
        
        int i = 0;
        int j = numbers.length-1;
        
        while(i<j)
        {
            int total = numbers[i] + numbers[j];
            if(total == target)
            {
                res[0] = i+1;
                res[1] = j+1;
                return res;
                
            }
            
            if(total > target)
            {
                j--;
            }
            else if(total < target)
            {
                i++;
            }
            
            else
            {
                i++;
                j--;
            }
        }
        
        return res;
    }
}