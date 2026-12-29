// Last updated: 12/29/2026, 11:17:14 PM
1class Solution {
2
3    public int maxProfit(int n, int[][] edges, int[] score) {
4        int[] pre = new int[n];
5        for (int[] e : edges) {
6            pre[e[1]] |= 1 << e[0];
7        }
8
9        int[] f = new int[1 << n];
10        java.util.Arrays.fill(f, -1);
11        f[0] = 0;
12        for (int s = 0; s < 1 << n; ++s) {
13            if (f[s] == -1) {
14                continue;
15            }
16            int pos = Integer.bitCount(s) + 1;
17            for (int v = 0; v < n; ++v) {
18                if (((s >> v) & 1) == 1 || (s & pre[v]) != pre[v]) {
19                    continue;
20                }
21                int t = s | (1 << v);
22                f[t] = Math.max(f[t], f[s] + pos * score[v]);
23            }
24        }
25        return f[(1 << n) - 1];
26    }
27}