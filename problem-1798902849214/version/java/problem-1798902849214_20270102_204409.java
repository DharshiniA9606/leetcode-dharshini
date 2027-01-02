// Last updated: 1/2/2027, 8:44:09 PM
1class Solution {
2    static final long MOD = 1000000007;
3
4    public int maximumPowerValue(int n) {
5        if (n <= 2) return 1;
6
7        int low = 1;
8        int high = n - 1;
9
10        while (low < high) {
11            int mid = low + (high - low) / 2;
12
13            double a = (n - mid) * Math.log(mid);
14            double b = (n - mid - 1) * Math.log(mid + 1);
15
16            if (a < b) {
17                low = mid + 1;
18            } else {
19                high = mid;
20            }
21        }
22
23        return (int) power(low, n - low);
24    }
25
26    private long power(long x, int y) {
27        long result = 1;
28
29        while (y > 0) {
30            if (y % 2 == 1) {
31                result = (result * x) % MOD;
32            }
33
34            x = (x * x) % MOD;
35            y /= 2;
36        }
37
38        return result;
39    }
40}