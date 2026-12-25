// Last updated: 12/25/2026, 8:21:52 PM
1class Solution {
2    public List<Integer> getRow(int rowIndex) {
3        List<Integer> ans = new ArrayList<>();
4        ans.add(1);
5
6        for(int i=0;i<rowIndex;i++){
7            List<Integer> newRow = new ArrayList<>();
8            newRow.add(1);
9            for(int j=1;j<ans.size();j++){
10                newRow.add(ans.get(j-1) + ans.get(j));
11            }
12            newRow.add(1);
13            ans = newRow;
14        }
15
16        return ans;
17    }
18}