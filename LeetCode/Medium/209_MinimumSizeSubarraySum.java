/**
 * Problem Link : https://leetcode.com/problems/minimum-size-subarray-sum/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left=0;
        int minlength=Integer.MAX_VALUE;
        int window=0;
        for(int right=0;right<nums.length;right++){
            window+=nums[right];
            while(window>=target){
                minlength=Math.min(minlength,right-left+1);
                window-=nums[left];
                left++;
            }
        }
        return minlength==Integer.MAX_VALUE?0:minlength;
    }
}
