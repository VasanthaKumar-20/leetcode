class Solution {
    public boolean canJump(int[] nums) {
        int len=nums.length;
        int z=len-1;
        for(int i=len-2;i>=0;i--)
        {
            if(nums[i]>=z-i)
            {
                z=i;
            }
        }
        return z==0;
    }
}