// Last updated: 12/9/2026, 8:22:22 PM
1class Solution {
2    public double helper(double x, long n) {
3        if(n==0) return 1.0;
4        if(n==1) return x;
5        if(n%2==0){
6            return helper(x*x,n/2);
7        }
8        return x*helper(x,n-1);
9        
10    }
11    public double myPow(double x, int n) {
12        long N=n;
13        if(N<0){
14            return 1/helper(x,-N);
15        }
16        return helper(x,N);
17    }
18}