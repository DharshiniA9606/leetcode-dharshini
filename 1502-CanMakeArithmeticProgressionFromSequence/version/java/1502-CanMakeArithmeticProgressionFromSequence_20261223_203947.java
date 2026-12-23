// Last updated: 12/23/2026, 8:39:47 PM
1class Solution {
2    public boolean canMakeArithmeticProgression(int[] arr) {
3        Arrays.sort(arr);
4        int diff = arr[1]-arr[0];
5        for(int i=1;i<arr.length-1;i++){
6            if(arr[i+1]-arr[i]!=diff){
7                return false;
8            }
9        }
10        return true;
11    }
12}