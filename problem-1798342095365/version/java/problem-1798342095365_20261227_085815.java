// Last updated: 12/27/2026, 8:58:15 AM
1class Solution {
2
3    int gcd(int a, int b) {
4        while (b != 0) {
5            int temp = b;
6            b = a % b;
7            a = temp;
8        }
9        return a;
10    }
11
12    class Fenwick {
13        long[] bit1, bit2;
14        int n;
15
16        Fenwick(int n) {
17            this.n = n;
18            bit1 = new long[n + 2];
19            bit2 = new long[n + 2];
20        }
21
22        void update(long[] bit, int i, long val) {
23            while (i <= n + 1) {
24                bit[i] += val;
25                i += i & -i;
26            }
27        }
28
29        long sum(long[] bit, int i) {
30            long res = 0;
31            while (i > 0) {
32                res += bit[i];
33                i -= i & -i;
34            }
35            return res;
36        }
37
38        void rangeAdd(int l, int r) {
39            int L = l + 1;
40            int R = r + 1;
41
42            update(bit1, L, 1);
43            update(bit1, R + 1, -1);
44
45            update(bit2, L, l);
46            update(bit2, R + 1, -(r + 1));
47        }
48
49        long prefixSum(int r) {
50            int x = r + 1;
51            return x * sum(bit1, x) - sum(bit2, x);
52        }
53    }
54
55    public long[] countSubarrays(int[] nums, int[][] queries) {
56
57        int n = nums.length;
58        int q = queries.length;
59
60        long[] ans = new long[q];
61
62        int[] head = new int[n];
63        int[] next = new int[q];
64
65        java.util.Arrays.fill(head, -1);
66
67        for (int i = 0; i < q; i++) {
68            int l = queries[i][0];
69            next[i] = head[l];
70            head[l] = i;
71        }
72
73        Fenwick fw = new Fenwick(n);
74
75        int[] andV = new int[40];
76        int[] andE = new int[40];
77
78        int[] gcdV = new int[40];
79        int[] gcdE = new int[40];
80
81        int[] newAndV = new int[40];
82        int[] newAndE = new int[40];
83
84        int[] newGcdV = new int[40];
85        int[] newGcdE = new int[40];
86
87        int ac = 0, gc = 0;
88
89        for (int i = n - 1; i >= 0; i--) {
90
91            int na = 1;
92            newAndV[0] = nums[i];
93            newAndE[0] = i;
94
95            for (int j = 0; j < ac; j++) {
96
97                int v = nums[i] & andV[j];
98
99                if (v != newAndV[na - 1]) {
100                    newAndV[na] = v;
101                    na++;
102                }
103
104                newAndE[na - 1] = andE[j];
105            }
106
107            int ng = 1;
108            newGcdV[0] = nums[i];
109            newGcdE[0] = i;
110
111            for (int j = 0; j < gc; j++) {
112
113                int v = gcd(nums[i], gcdV[j]);
114
115                if (v != newGcdV[ng - 1]) {
116                    newGcdV[ng] = v;
117                    ng++;
118                }
119
120                newGcdE[ng - 1] = gcdE[j];
121            }
122
123            int a = 0, g = 0;
124            int left = i;
125
126            while (a < na && g < ng) {
127
128                int right = Math.min(
129                    newAndE[a], newGcdE[g]
130                );
131
132                if (newAndV[a] == newGcdV[g]) {
133                    fw.rangeAdd(left, right);
134                }
135
136                left = right + 1;
137
138                if (newAndE[a] == right) a++;
139                if (newGcdE[g] == right) g++;
140            }
141
142            int[] temp;
143
144            temp = andV;
145            andV = newAndV;
146            newAndV = temp;
147
148            temp = andE;
149            andE = newAndE;
150            newAndE = temp;
151
152            temp = gcdV;
153            gcdV = newGcdV;
154            newGcdV = temp;
155
156            temp = gcdE;
157            gcdE = newGcdE;
158            newGcdE = temp;
159
160            ac = na;
161            gc = ng;
162
163            for (int k = head[i]; k != -1; k = next[k]) {
164                int r = queries[k][1];
165                ans[k] = fw.prefixSum(r);
166            }
167        }
168
169        return ans;
170    }
171}