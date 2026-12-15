class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums[0];
        int count = 1;
        for(int i = 1; i<nums.length; i++){
            if(nums[i] == n){
                nums[i] = 1001;
            }
            else{
                n = nums[i];
                count++;
            }
        }
        Arrays.sort(nums);
        return count;
    }
}