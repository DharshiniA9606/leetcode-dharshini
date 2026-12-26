// Last updated: 12/26/2026, 4:38:48 PM
1class Solution {
2    public boolean uniqueOccurrences(int[] arr) {
3        int n = arr.length;
4        int[] nums = new int[n];
5        int[] freq = new int[n];
6        int size = 0;
7        for (int i = 0; i < n; i++) {
8            int index = -1;
9            for (int j = 0; j < size; j++) {
10                if (nums[j] == arr[i]) {
11                    index = j;
12                    break;
13                }
14            }
15            if (index == -1) {
16                nums[size] = arr[i];
17                freq[size] = 1;
18                size++;
19            } else {
20                freq[index]++;
21            }
22        }
23        for (int i = 0; i < size; i++) {
24            for (int j = i + 1; j < size; j++) {
25                if (freq[i] == freq[j]) {
26                    return false;
27                }
28            }
29        }
30        return true;
31    }
32}