// Last updated: 12/15/2026, 10:22:48 PM
1
2class Solution {
3    public int repeatedStringMatch(String a, String b) {
4
5        StringBuilder sb = new StringBuilder(a);
6        int count = 1;
7
8        while (sb.length() < b.length()) {
9            sb.append(a);
10            count++;
11        }
12
13        if (sb.toString().contains(b)) {
14            return count;
15        }
16
17        sb.append(a);
18        count++;
19
20        if (sb.toString().contains(b)) {
21            return count;
22        }
23
24        return -1;
25    }
26}
27