// Title: Unique Paths
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/unique-paths/

class Solution {
    public int uniquePaths(int m, int n) {
        return f(0, 0, m, n, dp);
    }

    public int f(int row, int col, int m, int n, int[][] dp)
    {
        if(row == m - 1 && col == n - 1)
        {
            return 1;
        }

        int down = 0;
        if(row < m - 1) down = f(row + 1, col, m, n, dp);

        int right = 0;
        if(col < n - 1) right = f(row, col + 1, m , n, dp);

        return dp[row][col] = down + right;
        int[][] dp = new int[m][n];
        for(int[] nums : dp)
        {
            Arrays.fill(nums, -1);
        }
    }

        if(dp[row][col] != -1) return dp[row][col];
}
