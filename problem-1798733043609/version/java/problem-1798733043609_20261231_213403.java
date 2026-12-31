// Last updated: 12/31/2026, 9:34:03 PM
1class Solution {
2    public int findCenter(int[][] edges) {
3        int a = edges[0][0];
4        int b = edges[0][1];
5        return (a == edges[1][0] || a == edges[1][1]) ? a : b;
6    }
7}