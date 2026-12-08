/**
 * Problem Link : https://leetcode.com/problems/reverse-string/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public void reverseString(char[] s) {
        int start=0;
        int end=s.length-1;
        while(start<end){
            char temp=s[start];
            s[start]=s[end];
            s[end]=temp;
            start++;
            end--;
        }
        
    }
}
