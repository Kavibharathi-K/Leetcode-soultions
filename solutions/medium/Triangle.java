// Title: Triangle
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/triangle/

class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        if(triangle.size() == 1) return triangle.get(0).get(0);
    }

    public int backtrack(int index, int row, List<List<Integer>> list)
    {
        if(row == list.size() - 1) return list.get(row).get(index);
    }

        int case1 = list.get(row).get(index) + backtrack(index, row + 1, list);
        if(index < list.get(row).size()) 
        }
        return Math.min(case1, case2);

        int case1 = triangle.get(0).get(0) + backtrack(0, 1, triangle);
        int case2 = triangle.get(0).get(0) + backtrack(1, 1, triangle);

        return Math.min(case1, case2);

        int case2 = Integer.MAX_VALUE;
            case2 = list.get(row).get(index + 1) + backtrack(index + 1, row + 1, list);
        {

}
