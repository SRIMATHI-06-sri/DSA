/**
 * Problem Link : https://leetcode.com/problems/count-primes/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int countPrimes(int n) {
        boolean[] arr=new boolean[n];
        Arrays.fill(arr,true);
        int count=0;
        for(int i=2;i*i<n;i++){
            if(arr[i]){
                for(int j=i;i*j<n;j++){
                    arr[i*j]=false;
                }
            }

        }
        for(int i=2;i<n;i++){
            if(arr[i]){
                count++;
            }
        }
        return count;
    }
}
