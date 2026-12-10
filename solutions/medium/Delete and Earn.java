// Title: Delete and Earn
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/delete-and-earn/

    }

    public int dfs(int index, int[] nums, HashMap<Integer, Integer> map, int[] dp)
    {
        if(index < 0) return 0;

        int points = nums[index] * map.get(nums[index]);
        
        return dfs(arr.length - 1, arr, map, dp);
        int nextIndex = index - 1;
        if(index > 0 && nums[index - 1] == nums[index] -1)
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        int[] dp = new int[arr.length];
        if(dp[index] != -1) return dp[index];
        Arrays.fill(dp, -1);
        {
            nextIndex = index - 2;
        }

        int pick = points + dfs(nextIndex, nums, map, dp);
        int notPick = dfs(index - 1, nums, map, dp);

        }
            arr[i++] = key;
        {
        return dp[index] = Math.max(pick, notPick);
    }
}
