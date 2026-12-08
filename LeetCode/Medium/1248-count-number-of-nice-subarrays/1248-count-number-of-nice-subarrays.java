class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return helper(nums,k)-helper(nums,k-1);
    }

    public int helper(int[] nums,int k){
        if(k<0)return 0;
        int left = 0;
        int sum = 0;
        int count = 0;
        for(int i = 0;i<nums.length;i++){
            sum+=nums[i]%2;
            while(sum>k){
                sum-=nums[left]%2;
                left++;
            }
            count+=(i-left+1);
        }
        return count;
    }
}