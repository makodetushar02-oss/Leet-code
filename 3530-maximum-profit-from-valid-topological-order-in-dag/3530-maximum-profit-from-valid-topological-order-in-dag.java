class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
       
        if (edges.length == 0) {
            int[] sorted = score.clone();
            Arrays.sort(sorted);
            int total = 0;
            for (int i = 0; i < n; i++) {
                total += sorted[i] * (i + 1);
            }
            return total;
        }

       
        int[] need = new int[n];
        for (int[] e : edges) {
            need[e[1]] |= (1 << e[0]);
        }

        int totalMasks = 1 << n;
        int fullMask = totalMasks - 1;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            int cur = dp[mask];
            if (cur == -1) continue;

            int pos = Integer.bitCount(mask) + 1;
            int rem = fullMask ^ mask; 

            while (rem != 0) {
                int bit = rem & -rem;
                int node = Integer.numberOfTrailingZeros(bit);
                rem ^= bit;

                if ((mask & need[node]) == need[node]) {
                    int nextMask = mask | bit;
                    int candidate = cur + score[node] * pos;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return dp[fullMask];
    }
}