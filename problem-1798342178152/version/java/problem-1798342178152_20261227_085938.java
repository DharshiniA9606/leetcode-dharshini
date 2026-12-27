// Last updated: 12/27/2026, 8:59:38 AM
1class Solution {
2    public long countSubarrays(int[] nums) {
3        long ans = 0;
4        int[] andVal = new int[65];
5        int[] gcdVal = new int[65];
6        int[] count = new int[65];
7        int[] newAnd = new int[65];
8        int[] newGcd = new int[65];
9        int[] newCount = new int[65];
10        int size = 0;
11        for (int x : nums) {
12            int newSize = 0;
13            newAnd[newSize] = x;
14            newGcd[newSize] = x;
15            newCount[newSize] = 1;
16            newSize++;
17            for (int i = 0; i < size; i++) {
18                int a = andVal[i] & x;
19                int g = gcd(gcdVal[i], x);
20                if (a == newAnd[newSize - 1] &&
21                    g == newGcd[newSize - 1]) {
22                    newCount[newSize - 1] += count[i];
23                } else {
24                    newAnd[newSize] = a;
25                    newGcd[newSize] = g;
26                    newCount[newSize] = count[i];
27                    newSize++;
28                }
29            }
30            for (int i = 0; i < newSize; i++) {
31                if (newAnd[i] == newGcd[i]) {
32                    ans += newCount[i];
33                }
34            }
35            size = newSize;
36            for (int i = 0; i < size; i++) {
37                andVal[i] = newAnd[i];
38                gcdVal[i] = newGcd[i];
39                count[i] = newCount[i];
40            }
41        }
42        return ans;
43    }
44
45    private int gcd(int a, int b) {
46
47        while (b != 0) {
48            int temp = b;
49            b = a % b;
50            a = temp;
51        }
52
53        return a;
54    }
55}