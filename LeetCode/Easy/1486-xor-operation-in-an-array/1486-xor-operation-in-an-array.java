class Solution {
    public int xorOperation(int n, int start) {
        int[] prefix = new int[n];
        prefix[0] = start;
        for(int i = 1;i<n;i++){
            prefix[i] = start+2*i;
        }

        int xor = 0;
        for(int i = 0;i<n;i++){
            xor = xor^prefix[i];
        }
        return xor;
    }
}