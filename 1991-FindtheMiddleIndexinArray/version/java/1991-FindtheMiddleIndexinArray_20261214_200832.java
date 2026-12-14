// Last updated: 12/14/2026, 8:08:32 PM
1class Solution {
2    public int findMiddleIndex(int[] nums) {
3        int n=nums.length;
4        int left=0;
5        int right=0;
6        for(int i=0;i<n;i++){
7            right+=nums[i];
8        }
9        for(int i=0;i<n;i++){
10            right-=nums[i];
11            if(left==right){
12                return i;
13            }
14            left+=nums[i];
15        }
16        return -1;
17
18    }
19}