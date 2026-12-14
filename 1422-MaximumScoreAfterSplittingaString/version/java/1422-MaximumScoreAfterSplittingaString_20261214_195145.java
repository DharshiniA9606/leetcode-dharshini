// Last updated: 12/14/2026, 7:51:45 PM
1class Solution {
2    public int maxScore(String s) {
3        int one=0;
4        int zero=0;
5        int max=0;
6        for(int i=0;i<s.length();i++){
7            if(s.charAt(i)=='1'){
8                one++;
9            }
10        }
11        for(int i=0;i<s.length()-1;i++){
12            if(s.charAt(i)=='0'){
13                zero++;
14            }
15            else{
16                one--;
17            }
18            max = Math.max(max,one+zero);
19        }
20        return max;
21    }
22}