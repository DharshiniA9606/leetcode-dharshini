// Last updated: 12/23/2026, 8:12:52 PM
1class Solution {
2    public int isPrefixOfWord(String sentence, String searchWord) {
3        String[] word = sentence.split(" ");
4        for(int i=0;i<word.length;i++){
5            if(word[i].startsWith(searchWord)){
6                return i+1;
7            }
8        }
9        return -1;
10    }
11}