// Last updated: 12/10/2026, 8:44:09 PM
1
2class Solution {
3    public int pivotIndex(int[] nums) {
4        int left=0;
5        int right=0;
6        for(int i=0;i<nums.length;i++){
7            right+=nums[i];
8        }
9        for(int i=0;i<nums.length;i++){
10            right-=nums[i];
11            if(right==left){
12                return i;
13            }
14            left+=nums[i];
15        }
16        return -1;
17    }
18}