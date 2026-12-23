class Solution {
    public void moveZeroes(int[] nums) {
        int l =0, r=0;
        int n = nums.length;
        for( r=0;r<n;r++)
        {
            if(nums[r]!=0)
            {
                int temp = nums[r];
                nums[r] = nums[l];
                nums[l] = temp;
                l++;
            }
        }
    }
}