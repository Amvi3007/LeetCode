class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = 0;
        for(int i = 0;i<piles.length;i++){
            if(max<piles[i]){
                max = piles[i];
            }
        }

        int low = 1;
        int high = max;
        int ans = 0;
        while(low<=high){
            int mid = low + (high - low)/2;
            if(cando(mid,piles,h)){
                ans = mid;
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return ans;
    }

    public boolean cando(int time,int[] piles,int h){
        double hours = 0;
        for(int x : piles){
            if(x%time==0){
                hours+=(x/time);
            }else{
                hours+=(x/time)+1;
            }
        }
        return hours<=h;
    }
}