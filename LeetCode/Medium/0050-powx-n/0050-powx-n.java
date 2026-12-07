class Solution {
    public double myPow(double x, int n) {
        return helper(x,n);
    }

    public double helper(double x,long n){
        if(n==0)return 1;
        if(n==1)return x;
        double half = 1;
        if(n<0){
            n = -n;
            return 1/helper(x,n);
        }
        half = helper(x,n/2);
        if(n%2==0){
            return half*half;
        }
        return x*half*half;
    }
}