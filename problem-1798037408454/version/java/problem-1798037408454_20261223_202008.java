// Last updated: 12/23/2026, 8:20:08 PM
1class Solution {
2    public int prefixCount(String[] words, String pref) {
3        int count=0;
4        for (int i = 0; i < words.length; i++) {
5            if (words[i].startsWith(pref)) {
6                count++;
7                
8            }
9        }
10        return count;
11    }
12}
13