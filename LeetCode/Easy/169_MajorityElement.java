/**
 * Problem Link : https://leetcode.com/problems/majority-element/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        return nums[nums.length/2];
    }
}
