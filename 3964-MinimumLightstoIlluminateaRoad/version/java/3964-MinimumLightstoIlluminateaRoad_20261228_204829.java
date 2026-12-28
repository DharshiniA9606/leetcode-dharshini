// Last updated: 12/28/2026, 8:48:29 PM
1class Solution {
2    public int minLights(int[] lights) {
3        int n = lights.length;
4        int[] lit = new int[n + 1];
5        for (int i = 0; i < n; i++) {
6            int v = lights[i];
7            if (v > 0) {
8                lit[Math.max(0, i - v)]++;
9                lit[Math.min(n, i + v + 1)]--;
10            }
11        }
12        Arrays.parallelPrefix(lit, Integer::sum);
13        int ans = 0;
14        for (int i = 0; i < n;)
15            if (lit[i] > 0) {
16                i++;
17            } else {  
18                ans++;
19                i += 3;
20            }
21        return ans;
22    }
23}