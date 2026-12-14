// Last updated: 12/14/2026, 7:47:19 PM
1class Solution {
2    public boolean rotateString(String s, String goal) {
3        if(s.length()!=goal.length()){
4            return false;
5        }
6        String str = s+s;
7        return str.contains(goal);
8    }
9}