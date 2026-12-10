// Last updated: 12/10/2026, 8:35:50 PM
1class Solution {
2    public void merge(int[] nums1, int m, int[] nums2, int n) {
3        int i=m;
4        for(int j=0;j<n;j++){
5            
6            nums1[i]=nums2[j];
7            i++;
8        }
9        Arrays.sort(nums1);
10    }
11}