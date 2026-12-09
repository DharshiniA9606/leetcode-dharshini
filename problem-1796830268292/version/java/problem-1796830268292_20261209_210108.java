// Last updated: 12/9/2026, 9:01:08 PM
1class Solution {
2    public int[] runningSum(int[] nums) {
3        int n=nums.length;
4        int dp[] = new int[n];
5        dp[0]=nums[0];
6        for(int i=1;i<n;i++){
7            dp[i]=dp[i-1]+nums[i];
8        }
9        return dp;
10    }
11}