// Last updated: 12/14/2026, 9:36:17 PM
1class Solution {
2    public int[] leftRightDifference(int[] nums) {
3        int right=0;
4        for(int i=0;i<nums.length;i++){
5            right+=nums[i];
6        }   
7        int l[] = new int[nums.length];
8        for(int i=nums.length-1;i>=0;i--){
9            for(int j=i-1;j>=0;j--){
10                l[i]+=nums[j];
11            }
12        }
13        for(int i=0;i<nums.length;i++){
14            right-=nums[i];
15            nums[i]=Math.abs(right-l[i]);
16        }
17        return nums;
18    }
19}