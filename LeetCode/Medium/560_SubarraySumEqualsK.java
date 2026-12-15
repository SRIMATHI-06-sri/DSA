/**
 * Problem Link : https://leetcode.com/problems/subarray-sum-equals-k/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int sum=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            int req=sum-k;
            count+=map.getOrDefault(req,0);
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        return count;
    }
}
