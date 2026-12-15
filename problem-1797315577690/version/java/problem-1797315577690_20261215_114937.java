// Last updated: 12/15/2026, 11:49:37 AM
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        HashMap<Character,Integer> map1 = new HashMap<>();
4        HashMap<Character,Integer> map2 = new HashMap<>();
5        for(char c : s.toCharArray()){
6            map1.put(c,map1.getOrDefault(c,0)+1);
7        }
8        for(char c : t.toCharArray()){
9            map2.put(c,map2.getOrDefault(c,0)+1);
10        }
11        return map1.equals(map2);
12
13    }
14}