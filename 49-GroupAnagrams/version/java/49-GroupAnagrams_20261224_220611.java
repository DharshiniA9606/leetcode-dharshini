// Last updated: 12/24/2026, 10:06:11 PM
1class Solution {
2        public List<List<String>> groupAnagrams(String[] strs) {
3        if (strs == null || strs.length == 0) return new ArrayList<>();
4        Map<String, List<String>> map = new HashMap<>();
5        for (String s : strs) {
6            char[] ca = s.toCharArray();
7            Arrays.sort(ca);
8            String keyStr = String.valueOf(ca);
9            if (!map.containsKey(keyStr)) map.put(keyStr, new ArrayList<>());
10            map.get(keyStr).add(s);
11        }
12        return new ArrayList<>(map.values());
13    }
14}    