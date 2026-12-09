// Last updated: 12/9/2026, 10:08:21 AM
1class Solution {
2    public void merge(int[] num1, int m, int[] num2, int n) {
3        int i =m-1;
4        int j=n-1;
5        int k=m+n-1;
6        while(j>=0&&i>=0){
7            if(num1[i]>num2[j]){
8                num1[k]=num1[i];
9                i--;
10            }
11            else{
12                num1[k]=num2[j];
13                j--;
14            }
15            k--;
16        }
17        while(j>=0){
18            num1[k]=num2[j];
19            j--;
20            k--;
21        }
22        
23    }
24}