// Title: Minimum Falling Path Sum
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/minimum-falling-path-sum/

        int result = Integer.MAX_VALUE;
        }
            }
        for(int i = 0; i < n; i++)
        {
            result = Math.min(result, dp[n - 1][i]);
        }
        return result;
    }

    public int f(int row, int col, int[][] matrix, int n, int[][] dp)
    {
        if(row == 0) return matrix[0][col];
        if(dp[row][col] != -1) return dp[row][col];

        int up = matrix[row][col] + f(row - 1, col, matrix, n, dp);

        int left = Integer.MAX_VALUE;
        if(col > 0) left = matrix[row][col] + f(row - 1, col - 1, matrix, n, dp);

        int right = Integer.MAX_VALUE;
                dp[row][col] = Math.min(down, Math.min(left, right));

                if(col < n - 1) right = matrix[row][col] + dp[row - 1][col + 1];
                int right = Integer.MAX_VALUE;

                if(col > 0) left = matrix[row][col] + dp[row - 1][col - 1];
                int left = Integer.MAX_VALUE;

                int down = matrix[row][col] + dp[row - 1][col];
