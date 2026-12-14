class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] ans = new int[2];
        int left = 0;
        int right = nums.length-1;

        int mid = 0;
        int x = -1;
        while(left<=right){
            mid = left + (right - left)/2;
            if(nums[mid]==target){
                x = mid;
                right = mid-1;
            }else if(nums[mid]>target){
                right = mid-1;
            }else{
                left = mid+1;
            }
        }
        ans[0] = x;

        left = 0;
        right = nums.length-1;
        x = -1;
        mid = 0;
        while(left<=right){
            mid = left + (right - left)/2;
            if(nums[mid] == target){
                x = mid;
                left = mid+1;
            }else if(nums[mid]>target){
                right = mid-1;
            }else{
                left = mid+1;
            }
        }

        ans[1] = x;
        return  ans;
    }
}