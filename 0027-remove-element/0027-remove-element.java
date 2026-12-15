class Solution {
    public int removeElement(int[] nums, int val) {
        int n = nums.length;
        
        int count = 0;
        
        for(int i = 0; i<n; i++){
            if(nums[i] != val){
                count++;
            }
            else
            {
                nums[i] = Integer.MAX_VALUE;
            }
        }
        Arrays.sort(nums);
        
        return count;
    }
}