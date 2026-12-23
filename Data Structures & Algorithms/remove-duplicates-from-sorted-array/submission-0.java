class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int write = 1;
        int read = 1;
        while(read < n)
        {
            if(nums[read] != nums[read-1])
            {
                nums[write] = nums[read];
                write++;
            }
            read++;
        }
        return write;
    }
}