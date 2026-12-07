class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0;i<nums1.length;i++){
            set.add(nums1[i]);
        }

        LinkedHashSet<Integer> set2 = new LinkedHashSet<>();
        for(int i = 0;i<nums2.length;i++){
            if(set.contains(nums2[i])){
                set2.add(nums2[i]);
            }
        }
        int[] ans = new int[set2.size()];
        int i = 0;
        for(int s : set2){
            ans[i++] = s;
        }
        return ans;
    }
}