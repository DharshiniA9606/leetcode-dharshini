// Last updated: 12/22/2026, 8:01:27 PM
1class Solution {
2    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
3        int[] ans = new int[nums1.length];
4        for (int i = 0; i < nums1.length; i++) {
5            ans[i] = -1;
6            for (int j = 0; j < nums2.length; j++) {
7                if (nums1[i] == nums2[j]) {
8                    for (int k = j + 1; k < nums2.length; k++) {
9                        if (nums2[k] > nums2[j]) {
10                            ans[i] = nums2[k];
11                            break;
12                        }
13                    }
14                    break;
15                }
16            }
17        }
18        return ans;
19    }
20}