// Title: N-th Tribonacci Number
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/n-th-tribonacci-number/

class Solution {
    public int tribonacci(int n) {
        return dfs(n, dp);
    }

    public int dfs(int n, int[] dp)
    {
        if(n == 0) return 0;
    }
        if(n == 1 || n == 2) return 1;

        int previous = dfs(n - 1, dp);
        int previous1 = dfs(n - 2, dp);

        return dp[n] = previous + previous1 + previous2;
        int previous2 = dfs(n - 3, dp);
        if(dp[n] != -1) return dp[n];
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
}
