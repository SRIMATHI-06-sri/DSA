/**
 * Problem Link : https://leetcode.com/problems/find-pivot-index/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int pivotIndex(int[] nums) {
        int leftsum=0;
        int totalsum=0;
        for(int i=0;i<nums.length;i++){
            totalsum+=nums[i];
        }
        for(int i=0;i<nums.length;i++){
            int rightsum=totalsum-leftsum-nums[i];
            if(leftsum==rightsum){
                return i;
            }
            else{
                leftsum+=nums[i];
            }
        }
        return -1;
    }
}
