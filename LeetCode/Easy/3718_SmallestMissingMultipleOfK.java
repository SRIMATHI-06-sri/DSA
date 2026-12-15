/**
 * Problem Link : https://leetcode.com/problems/smallest-missing-multiple-of-k/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int missingMultiple(int[] nums, int k) {
        HashSet <Integer> set=new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        int multiple=k;
        while(set.contains(multiple)){
            multiple+=k;
        }
        return multiple;

    }
}
