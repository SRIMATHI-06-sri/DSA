/**
 * Problem Link : https://leetcode.com/problems/container-with-most-water/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int maxArea(int[] height) {
        int l=0;
        int r=height.length-1;
        int maxarea=0;
        while(l<r){
            int h=0;
            int w=0;
            int area=1;
            h=Math.min(height[l],height[r]);
            w=r-l;
            area=h*w;
            maxarea=Math.max(maxarea,area);
            if(height[l]<height[r]){
                l++;
            }
            else{
                r--;
            }
        }
        return maxarea;
    }
}
