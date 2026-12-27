// Last updated: 12/27/2026, 8:53:33 AM
1import java.util.*;
2
3class Solution {
4    public long findPermutationDifference(String s, String t) {
5        int n = s.length();
6        Queue<Integer>[] pos = new LinkedList[26];
7        for (int i = 0; i < 26; i++) {
8            pos[i] = new LinkedList<>();
9        }
10        for (int i = 0; i < n; i++) {
11            int c = s.charAt(i) - 'a';
12            pos[c].offer(i);
13        }
14        long ans = 0;
15        for (int i = 0; i < n; i++) {
16            int c = t.charAt(i) - 'a';
17            int j = pos[c].poll();
18            ans += Math.abs(i - j);
19        }
20        return ans;
21    }
22}