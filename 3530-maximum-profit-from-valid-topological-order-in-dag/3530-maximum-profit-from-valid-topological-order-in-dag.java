import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        final int maxMask = 1 << n;
        // need[i] := bitmask of all nodes that must be placed before node i
        int[] need = new int[n];
        // dp[mask] := max profit from placing the set of nodes in mask
        int[] dp = new int[maxMask];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int[] edge : edges) {
            need[edge[1]] |= 1 << edge[0];
        }

        for (int mask = 0; mask < maxMask; mask++) {
            if (dp[mask] == -1) continue;
            int pos = Integer.bitCount(mask) + 1; // 1-based position
            for (int i = 0; i < n; i++) {
                if ((mask >> i & 1) == 1) continue; // already placed
                if ((mask & need[i]) == need[i]) {  // all prereqs satisfied
                    int newMask = mask | (1 << i);
                    dp[newMask] = Math.max(dp[newMask], dp[mask] + score[i] * pos);
                }
            }
        }
        return dp[maxMask - 1];
    }
}   