class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums[0];
        int count = 1;
        int counter = 1;
        for(int i = 1; i<nums.length; i++){
            if(nums[i] != n){
                counter = 0;
            }
            
            if(nums[i] == n && counter >= 2){
                nums[i] = Integer.MAX_VALUE;
            
            }
            else{
                n = nums[i];
                count++;
                counter++;
            }
        }
        Arrays.sort(nums);
        return count;
    }
}