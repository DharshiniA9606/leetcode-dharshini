// Last updated: 12/23/2026, 8:08:28 PM
1class Solution {
2    public List<String> stringMatching(String[] words) {
3        String join = String.join(" ",words);
4        List<String> ans = new ArrayList<>();
5        for(int i=0;i<words.length;i++){
6            if(join.indexOf(words[i])!=join.lastIndexOf(words[i])){
7                ans.add(words[i]);
8            }
9        }
10        return ans;
11    }
12}