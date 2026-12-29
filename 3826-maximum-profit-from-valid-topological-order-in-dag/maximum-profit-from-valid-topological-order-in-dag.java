
import java.util.*;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] pre = new int[n];

        // Store prerequisite nodes
        for (int[] e : edges) {
            pre[e[1]] |= (1 << e[0]);
        }

        int total = 1 << n;

        int[] dp = new int[total];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) continue;

            int count = Integer.bitCount(mask);

            for (int i = 0; i < n; i++) {

                // Check if node is not selected
                if ((mask & (1 << i)) == 0) {

                    // Check if all prerequisites are selected
                    if ((mask & pre[i]) == pre[i]) {

                        int newMask = mask | (1 << i);

                        int profit = dp[mask]
                                   + score[i] * (count + 1);

                        dp[newMask] = Math.max(
                            dp[newMask], profit
                        );
                    }
                }
            }
        }

        return dp[total - 1];
    }
}
