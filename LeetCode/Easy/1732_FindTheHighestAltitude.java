/**
 * Problem Link : https://leetcode.com/problems/find-the-highest-altitude/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int largestAltitude(int[] gain) {
        int currentalt=0;
        int maxalt=0;
        for(int i=0;i<gain.length;i++){
            currentalt+=gain[i];
            maxalt=Math.max(currentalt,maxalt);
        }
        return maxalt;
    }
}
