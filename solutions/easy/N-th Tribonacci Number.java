// Title: N-th Tribonacci Number
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/n-th-tribonacci-number/

class Solution {
    public int tribonacci(int n) {
        if(n == 0) return 0;
        if(n == 1 || n == 2) return 1;
        int[] dp = new int[n + 1];
        return dfs(n, dp);
    }

    public int dfs(int n, int[] dp)
    {
        dp[0] = 0;
        dp[1] = 1;
        dp[2] = 1;

        for(int i = 3; i <= n; i++)
        {
            int previous = dp[i - 1];
            int previous1 = dp[i - 2];
            int previous2 = dp[i - 3];

            dp[i] = previous + previous1 + previous2;
        }

        return dp[n];
    }
}
