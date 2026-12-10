// Last updated: 12/10/2026, 2:37:46 PM
1class Solution {
2    public int largestAltitude(int[] gain) {
3        int max=0;
4        int alt=0;
5        for(int i=0;i<gain.length;i++){
6            alt = alt+gain[i];
7            max = Math.max(alt,max);
8        }
9        return max;
10    }
11}