
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] s = new long[n + 1];
        long[] c = new long[n + 1];

        // Build prefix sums
        for (int i = 0; i < n; i++) {
            s[i + 1] = s[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        // dp[i] = minimum cost to divide first i elements
        long[] dp = new long[n + 1];

        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {

            for (int j = 0; j < i; j++) {

                long currentCost =
                    dp[j]
                    + s[i] * (c[i] - c[j])
                    + (long) k * (c[n] - c[j]);

                dp[i] = Math.min(dp[i], currentCost);
            }
        }

        return dp[n];
    }
}
