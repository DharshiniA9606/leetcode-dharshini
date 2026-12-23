// Last updated: 12/23/2026, 8:32:16 PM
1class Solution {
2    public int countPrefixSuffixPairs(String[] words) {
3        int count=0;
4        for(int i=0;i<words.length;i++){
5            for(int j=i+1;j<words.length;j++){
6                if(words[j].startsWith(words[i]) && words[j].endsWith(words[i])){
7                    count++;
8                }
9            }
10        }
11        return count;
12    }
13}