// Last updated: 12/25/2026, 8:22:19 PM
class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> res=new ArrayList<>();
        long ans=1;
        for(int i=0;i<=rowIndex;i++){
            res.add((int) ans);
            ans=ans*(rowIndex-i)/(i+1);
        }
        return res;
    }
}