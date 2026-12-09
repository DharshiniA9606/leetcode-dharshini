// Last updated: 12/9/2026, 9:10:00 PM
1class Solution {
2    public String toLowerCase(String s) {
3        String res="";
4        for(int i=0;i<s.length();i++){
5            char ch = s.charAt(i);
6            if(65<=ch && ch<=90){
7                res+=(char) (ch+32);
8            }
9            else{
10                res+=ch;
11            }
12        }
13        return res;
14    }
15}