// Last updated: 12/23/2026, 9:33:24 PM
1class Solution {
2    public int pivotInteger(int n) {
3        for (int x = 1; x <= n; x++) {
4            int left = 0;
5            int right = 0;
6
7            for (int i = 1; i <= x; i++) {
8                left += i;
9            }
10
11            for (int j = x; j <= n; j++) {
12                right += j;
13            }
14
15            if (left == right) {
16                return x;
17            }
18        }
19
20        return -1;
21    }
22}