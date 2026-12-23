class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int n =nums.length;
        int[] res = new int[n];
        int e=0;
        int o = n-1;
        for(int i=0;i<n;i++)
        {
            if(nums[i] % 2 == 0)
            {
              res[e] = nums[i];
              e++;
            }
            else
            {
                res[o] = nums[i];
                o--;
            }
        }
        return res;
    }
}