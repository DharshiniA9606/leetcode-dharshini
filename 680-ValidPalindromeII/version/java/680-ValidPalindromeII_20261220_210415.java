// Last updated: 12/20/2026, 9:04:15 PM
1class Solution {
2    public boolean validPalindrome(String s) {
3        boolean a = false;
4        int i=0,j=s.length()-1;
5        int previ=-1;
6        int prevj=-1;
7        while(i<j){
8            if(s.charAt(i)!=s.charAt(j)){
9                if (!a) {
10                    a = true;
11                    previ = i;      
12                    prevj = j-1;
13                    i++;        
14                }else if(previ != -1) {
15                    i = previ;
16                    j = prevj;
17                    previ=-1;
18                } else {
19                    return false;
20                }
21            }
22            else {
23                i++;
24                j--;
25            }
26        }
27        return true;
28    }
29}