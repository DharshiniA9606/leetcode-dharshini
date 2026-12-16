// Last updated: 12/16/2026, 3:12:09 PM
1class Solution {
2    public int longestSubarray(int[] nums) {
3        int ans = 1, prevKeep = 0, keep = 1, changed = 1;
4
5        for (int i = 1; i < nums.length; i++) {
6            boolean ordered = nums[i] >= nums[i - 1];
7            int nextChanged = ordered ? changed + 1 : 2;
8
9            if (i >= 2 && nums[i] >= nums[i - 2]) {
10                nextChanged = Math.max(nextChanged, prevKeep + 2);
11            }
12
13            ans = Math.max(ans, Math.max(keep + 1, nextChanged));
14            prevKeep = keep;
15            keep = ordered ? keep + 1 : 1;
16            changed = nextChanged;
17        }
18
19        return ans;
20    }
21}