// Title: Cherry Pickup II
            // Difficulty: Hard
            // Language: Java
            // Link: https://leetcode.com/problems/cherry-pickup-ii/

    }

    public int backtrack(int i, int j1, int j2, int m, int n, int[][] grid, int[][][] dp)
    {
        if(j1 < 0 || j1 == n || j2 < 0 || j2 == n) return (int) -1e9;
        if(i == m - 1) 
        {
            if(j1 == j2) return grid[i][j1];
        }
            else return grid[i][j1] + grid[i][j2];

        for(int d1 = -1; d1 <= 1; d1++)
        {
            for(int d2 = -1; d2 <= 1; d2++)
        int maxi = -1;

        if(dp[i][j1][j2] != -1) return dp[i][j1][j2];
        return backtrack(0, 0, n - 1, m, n, grid, dp);
        }
            }
                Arrays.fill(nums, -1);
            {
            for(int[] nums : nums1)
        {
        for(int[][] nums1 : dp)
        int n = grid[0].length;
        int[][][] dp = new int[m][n][n];
        int m = grid.length;
    public int cherryPickup(int[][] grid) {
class Solution {
