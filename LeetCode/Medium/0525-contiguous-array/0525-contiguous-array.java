class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int[] nums2 = new int[nums.length];
        for(int i = 0;i<nums.length;i++){
            if(nums[i] == 0){
                nums2[i] = -1;
            }
            else{
                nums2[i] = nums[i];
            }
        }

        int prefix[] = new int[nums.length];

        prefix[0] = nums2[0];
        for(int i = 1;i<prefix.length;i++){
            prefix[i] = prefix[i-1]+nums2[i];
        }

        int max = 0;
        for(int i = 0;i<nums2.length;i++){
            if(prefix[i] == 0){
                    max = i+1;
            }else{
                if(map.containsKey(prefix[i])){
                    max = Math.max(max,i-map.get(prefix[i]));
                }else{
                    map.put(prefix[i],i);
                }
            }
        }
        return max;
    }
}