class Solution {
    public int solve(int[] cost,Integer[] dp,int n){
        if(n <= 1) return cost[n];
        if(dp[n] != null) return dp[n];
        return dp[n] = (cost[n] + Math.min(solve(cost,dp,n-1),solve(cost,dp,n-2)));
    }
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        Integer[] dp = new Integer[n+1];
        return Math.min(solve(cost,dp,n-1),solve(cost,dp,n-2));
    }
}