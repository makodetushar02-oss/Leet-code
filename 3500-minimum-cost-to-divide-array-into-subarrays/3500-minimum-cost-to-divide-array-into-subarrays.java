class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] pre = new long[n];
        pre[0] = nums[0];
        for(int i= 1; i< n; i++){
            pre[i] = pre[i-1] + nums[i];
        }
        long[] suf= new long[n+1];
        for(int i = n-1; i >= 0; i--){
            suf[i] = suf[i+1] + cost[i];
        }
        long[] dp = new long[n+1];
        dp[n] = 0;
        for(int l =n-1; l >= 0;l--){
            long best = Long.MAX_VALUE;
            for(int r = l; r < n; r++){
                long subcost = suf[l] - suf[r+1];
                long current = (pre[r] + k )* subcost + k*suf[r+1]+dp[r+1];
                if(current < best){
                    best = current;
                }
            }
            dp[l] = best;
        }
        return dp[0];
    }
}