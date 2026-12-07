/**
 * Problem Link : https://leetcode.com/problems/richest-customer-wealth/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int maximumWealth(int[][] accounts) {
        int maxw=0;
        for(int i=0;i<accounts.length;i++){
            int w=0;
            for(int j=0;j<accounts[i].length;j++){
                w+=accounts[i][j];
            }
            if(maxw<w){
                    maxw=w;
                }
        }
        return maxw;
    }
}
