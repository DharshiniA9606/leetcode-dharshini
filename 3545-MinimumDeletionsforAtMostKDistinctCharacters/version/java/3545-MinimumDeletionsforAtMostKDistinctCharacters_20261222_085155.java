// Last updated: 12/22/2026, 8:51:55 AM
1class Solution {
2    public int minDeletion(String s, int k) {
3        int[] freq = new int[26];
4        for (char ch : s.toCharArray()) freq[ch - 'a']++;
5
6        List<Integer> f = new ArrayList<>();
7        for (int x : freq)
8            if (x > 0) f.add(x);
9
10        Collections.sort(f);
11
12        int remove = Math.max(0, f.size() - k);
13        int ans = 0;
14        for (int i = 0; i < remove; i++) ans += f.get(i);
15
16        return ans;
17    }
18}