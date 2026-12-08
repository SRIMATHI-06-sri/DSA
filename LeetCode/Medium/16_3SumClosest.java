/**
 * Problem Link : https://leetcode.com/problems/3sum-closest/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int closestsum=nums[0]+nums[1]+nums[2];
        for(int i=0;i<nums.length-2;i++){
            int l=i+1;
            int r=nums.length-1;
            while(l<r){
            int sum=nums[i]+nums[l]+nums[r];
            if(Math.abs(sum-target)<Math.abs(closestsum-target)){
                closestsum=sum;
            }
            else if(sum==target){
                return sum;
            }
            else if(sum<target){
                l++;
            }
            else{
                r--;
            }
            }
        }
        return closestsum;
    }
}
