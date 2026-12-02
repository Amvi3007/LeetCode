class Solution {
    public int solve(int[] dp,int n,int[] nums){
        if(n<0)return 0;
        if(n==0)return nums[0];
        if(dp[n]!=-1){
            return dp[n];
        }
        int pick = nums[n]+solve(dp,n-2,nums);
        int skip = solve(dp,n-1,nums);
        dp[n] = Math.max(pick,skip);
        return dp[n];
    }
    public int rob(int[] nums) {
        int []dp = new int[nums.length];
        Arrays.fill(dp,-1);
        int ans = solve(dp,nums.length-1,nums);
        return ans;
    }
}