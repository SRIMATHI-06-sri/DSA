/**
 * Problem Link : https://leetcode.com/problems/rotate-image/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public void rotate(int[][] matrix) {
        int r=matrix.length;
        int c=matrix[0].length;
        for(int i=0;i<r;i++){
            for(int j=i+1;j<c;j++){
                swap(matrix,i,j);
            }
        }
        for(int i=0;i<r;i++){
            for(int j=0;j<c/2;j++){
                swap1(matrix,i,j,c);
            }
        }


    }
    private void swap(int[][] matrix,int i,int j){
        int temp=matrix[i][j];
        matrix[i][j]=matrix[j][i];
        matrix[j][i]=temp;
    }
    private void swap1(int[][] matrix,int i,int j,int c){
        int temp=matrix[i][j];
        matrix[i][j]=matrix[i][c-j-1];
        matrix[i][c-j-1]=temp;
        }
}
