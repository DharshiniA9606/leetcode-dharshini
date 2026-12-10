// Last updated: 12/10/2026, 8:30:04 PM
1class Solution {
2    public int findNumbers(int[] nums) {
3        int n = nums.length;
4        int c=0;
5        for(int i=0;i<n;i++){
6            String s = String.valueOf(nums[i]);
7            if(s.length()%2==0){
8                c++;
9            }
10        }
11        return c;
12    }
13}