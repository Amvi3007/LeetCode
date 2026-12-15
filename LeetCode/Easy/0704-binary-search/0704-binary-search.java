class Solution {
    public int search(int[] nums, int target) {
        return help(0,nums.length-1,nums,target);
    }

    public int help(int left,int right,int[] nums,int target){
        if(left>right){
            return -1;
        }
        int mid = left + (right - left)/2;
        if(nums[mid] == target){
            return mid;
        }
        if(target<nums[mid]){
            return help(left,mid-1,nums,target);
        }
        return help(mid+1,right,nums,target);
    }
}