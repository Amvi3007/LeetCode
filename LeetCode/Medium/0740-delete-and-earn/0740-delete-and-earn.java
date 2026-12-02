class Solution {
    public int deleteAndEarn(int[] nums) {
        int max = 0;
        for(int i = 0;i<nums.length;i++){
            max = Math.max(max,nums[i]);
        }

        int[] points = new int[max+1];
        for(int num:nums){
            points[num]+=num; 
        }

        int prev1 = points[0];
        int prev2 = Math.max(points[0],points[1]);
        for(int i = 2;i<points.length;i++){
            int pick = points[i]+prev1;
            int skip = prev2;
            int cur = Math.max(pick,skip);
            prev1 = prev2;
            prev2 = cur;
        }
        return prev2;
    }
}