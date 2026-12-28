/**
 * Problem Link : https://leetcode.com/problems/house-robber-ii/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        int a = case1(nums, 0, n-2);
        int b = case1(nums, 1, n-1);
        return Math.max(a, b);
    }
    private int case1(int[] nums, int start, int end) {
        int[] dp = new int[nums.length];
        dp[start] = nums[start];
        if(start == end) return dp[start];
        dp[start+1] = Math.max(nums[start], nums[start+1]);
        for(int i = start+2; i <= end; i++) {
            dp[i] = Math.max(nums[i] + dp[i-2], dp[i-1]);
        }
        return dp[end];
    }
}
