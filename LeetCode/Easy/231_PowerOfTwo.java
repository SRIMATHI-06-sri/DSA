/**
 * Problem Link : https://leetcode.com/problems/power-of-two/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public boolean isPowerOfTwo(int n) {
        return n>0 && (n&(n-1))==0;
    }
}
