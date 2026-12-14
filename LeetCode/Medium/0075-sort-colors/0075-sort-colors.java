class Solution {
    public void sortColors(int[] nums) {
        sort(0,nums.length-1,nums);
    }

    public void sort(int left,int right,int[] nums){
        if(left<right){
            int partition = pivot(left,right,nums);
            sort(left,partition-1,nums);
            sort(partition+1,right,nums);
        }
    }

    public int pivot(int left,int right,int[] nums){
        int i = left-1;
        int key = nums[right];
        for(int j = left;j<right;j++){
            if(nums[j]<=key){
                i++;
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }
        int temp = nums[i+1];
        nums[i+1] = key;
        nums[right] = temp; 

        return i+1;
    }
}