class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        if(n <= 1) return;
        k = k%n;
        if(k == 0) return;
        
        rev(nums, 0, n-k-1);
        rev(nums, n-k, n-1);
        rev(nums, 0, n-1);
    }
    
    public void rev(int[] arr,int a, int b)
    {
        while(a<b)
        {
            int temp = arr[a];
            arr[a] = arr[b];
            arr[b] = temp;
            
            a++;
            b--;
        }
    }
}