class Solution {

    public int solve(int[] dp,int n,int[] points){
        if(n<0)return 0;
        if(n==0)return points[0];
        if(dp[n]!=-1){
            return dp[n];
        }
        int pick = points[n] + solve(dp,n-2,points);
        int skip = solve(dp,n-1,points);
        dp[n] = Math.max(pick,skip);
        return dp[n];
    }

    public int deleteAndEarn(int[] nums) {
        int max = 0;
        for(int i = 0;i<nums.length;i++){
            max = Math.max(max,nums[i]);
        }

        int[] points = new int[max+1];
        for(int num:nums){
            points[num]+=num; 
        }

        int dp[] = new int[max+1];
        Arrays.fill(dp,-1);

        int x = solve(dp,max,points);
        return x;
    }
}