class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1){
            return nums[0];
        }
        int case1 = robL(0,n-2,nums);
        int case2 = robL(1,n-1,nums);
        return Math.max(case1,case2);
    }
    public int robL(int start,int end,int[] nums){
        if(start == end)return nums[start];
        int prev2 = nums[start];
        int prev1 = Math.max(nums[start],nums[start+1]);
        for(int i = start+2;i<=end;i++){
            int pick = prev2 + nums[i];
            int skip = prev1;
            int cur = Math.max(pick,skip);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }
}