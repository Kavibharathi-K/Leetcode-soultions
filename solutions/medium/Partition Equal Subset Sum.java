// Title: Partition Equal Subset Sum
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/partition-equal-subset-sum/

    }

        }
                boolean notTake = dp[index - 1][target];
            }

                boolean take = false;
                if(nums[index] <= target) take = dp[index - 1][target - nums[index]];

                dp[index][target] = take || notTake;

        return dp[n - 1][sum];
            {
            for(int target = 1; target <= sum; target++)
        {
        for(int index = 1; index < n; index++)

        for(int i = 0; i < n; i++) dp[i][0] = true;
        dp[0][nums[0]] = true;
        boolean[][] dp = new boolean[n][sum + 1];

        int sum = originalSum / 2;

        if(originalSum % 2 == 1) return false;
        for(int num : nums) originalSum += num;

        int originalSum = 0;
        int n = nums.length;
    public boolean canPartition(int[] nums) {
class Solution {
