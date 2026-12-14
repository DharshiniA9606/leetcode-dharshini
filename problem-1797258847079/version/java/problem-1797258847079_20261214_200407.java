// Last updated: 12/14/2026, 8:04:07 PM
1class Solution {
2    public int sumOddLengthSubarrays(int[] arr) {
3        int n=arr.length;
4        int sum=0;
5        for(int i=0;i<n;i++){
6            for(int j=i;j<n;j++){
7                int len=j-i+1;
8                if(len%2!=0){
9                    for(int k=i;k<=j;k++){
10                        sum+=arr[k];
11                    }
12                }
13            }
14        }
15        return sum;
16    }
17}