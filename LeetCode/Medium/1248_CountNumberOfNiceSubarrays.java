/**
 * Problem Link : https://leetcode.com/problems/count-number-of-nice-subarrays/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int sum=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2!=0){
                sum++;
            }
            count+=map.getOrDefault(sum-k,0);
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        return count;
    }
}
