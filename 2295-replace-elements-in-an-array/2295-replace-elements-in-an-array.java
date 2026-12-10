class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
         
        for(int i = 0; i <nums.length; i++){
            map.put(nums[i], i);
        } 
        
        for(int i = 0; i<operations.length; i++)
        {
            int a = operations[i][0];
            int b = operations[i][1];
            
            int idx = map.get(a);
            nums[idx] = b;
            
            map.remove(a);
            map.put(b,idx);
        }
        
        return nums;
    }
}