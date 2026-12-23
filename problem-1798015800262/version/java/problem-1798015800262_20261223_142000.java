// Last updated: 12/23/2026, 2:20:00 PM
1class Solution {
2    public String gcdOfStrings(String str1, String str2) {
3        if(!(str1+str2).equals(str2+str1)){
4            return "";
5        }
6        int a = str1.length();
7        int b = str2.length();
8        while(b!=0){
9            int temp=b;
10            b=a%b;
11            a=temp;
12        }
13        return str1.substring(0,a);
14    }
15}