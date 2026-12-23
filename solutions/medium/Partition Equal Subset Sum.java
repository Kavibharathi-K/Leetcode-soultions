// Title: Partition Equal Subset Sum
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/partition-equal-subset-sum/

class Solution {
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int originalSum = 0;

        for(int num : nums) originalSum += num;
        if(originalSum % 2 == 1) return false;

        int sum = originalSum / 2;
        boolean[][] dp = new boolean[n][sum + 1];

        for(int i = 0; i < n; i++) dp[i][0] = true;
        if(nums[0] <= sum) dp[0][nums[0]] = true;

        for(int index = 1; index < n; index++)
        {
            for(int target = 1; target <= sum; target++)
            {
                boolean notTake = dp[index - 1][target];

                boolean take = false;
                if(nums[index] <= target) take = dp[index - 1][target - nums[index]];

                dp[index][target] = take || notTake;
            }
        }

        return dp[n - 1][sum];

    }
