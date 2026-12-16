/**
 * Problem Link : https://leetcode.com/problems/make-sum-divisible-by-p/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int minSubarray(int[] nums, int p) {
        long total=0;
        for(int i=0;i<nums.length;i++){
            total+=nums[i];
        }
        int target = (int)(total%p);
        if(target==0){
            return 0;
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        long prefix=0;
        int minlength=nums.length;
        map.put(0,-1);
        for(int i=0;i<nums.length;i++){
            prefix=(prefix+nums[i])%p;
            int required = (int)((prefix-target+p)%p);
            if(map.containsKey(required)){
                int length = i-map.get(required);
                minlength=Math.min(minlength,length);
            }
            map.put((int)prefix,i);
        }
        return minlength==nums.length?-1:minlength;
    }
}
