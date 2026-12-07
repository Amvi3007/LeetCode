class Solution {
    HashSet<Integer> set = new HashSet<>();
    public boolean isHappy(int n) {
        if(n == 1){
            return true;
        }
        if(set.contains(n))return false;
        set.add(n);
        List<Integer> list = helper(n);
        int sum = 0;
        for(int i = 0;i<list.size();i++){
            sum+=list.get(i)*list.get(i);
        }
        return isHappy(sum);
    }
    public List<Integer> helper(int n){
        List<Integer> list = new ArrayList<>();
        while(n!=0){
            int ld = n%10;
            list.add(ld);
            n = n/10;
        }
        return list;
    }
}