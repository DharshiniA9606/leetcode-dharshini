// Last updated: 12/10/2026, 8:50:15 PM
1class Solution {
2    public int[] arrayChange(int[] nums, int[][] operations) {
3        int[] pos = new int[1_000_001];
4        for (int i = 0; i < nums.length; i++) {
5            pos[nums[i]] = i;
6        }
7        for (int[] op : operations) {
8            int i = pos[op[0]];
9            nums[i] = op[1];
10            pos[op[1]] = i;
11        }
12        return nums;
13    }
14}