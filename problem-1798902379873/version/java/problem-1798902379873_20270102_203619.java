// Last updated: 1/2/2027, 8:36:19 PM
1
2class Solution {
3    public int longestValidSubarray(int[] nums) {
4        int n = nums.length;
5        int maxLen = 0;
6        for (int i = 0; i < n; i++) {
7            long sum = 0;
8            HashSet<Integer> set = new HashSet<>();
9            for (int j = i; j < n; j++) {
10                sum += nums[j];
11                set.add(nums[j]);
12                int len = j - i + 1;
13                if (sum % len == 0) {
14                    long avg = sum / len;
15                    if (!set.contains((int) avg)) {
16                        maxLen = Math.max(maxLen, len);
17                    }
18                }
19            }
20        }
21        return maxLen;
22    }
23}