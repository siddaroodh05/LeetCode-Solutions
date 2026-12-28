class Solution {
    public int maxSubArray(int[] nums) {
        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        for(int i=1;i<=nums.length-1;i++){
            dp[i] = (dp[i-1]+nums[i]>nums[i]) ? dp[i-1]+nums[i] : nums[i];
        }
        int max=dp[0];
        for(int i=0;i<=dp.length-1;i++){
            max = (max>dp[i]) ? max : dp[i];
        }
        return max;
    }
}