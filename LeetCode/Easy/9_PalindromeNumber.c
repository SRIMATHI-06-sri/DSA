/**
 * Problem Link : https://leetcode.com/problems/palindrome-number/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

bool isPalindrome(int x) {
    long long int  copy,rev=0;
    copy=x;
    while(copy>0){
        rev*=10;
        rev+=(copy%10);
        copy/=10;
    }
    if(rev==x){
        return true;
    }else{
        return false;
    }
}
