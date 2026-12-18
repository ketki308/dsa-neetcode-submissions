class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<Integer> ds=new ArrayList<>();
        List<List<Integer>> res=new ArrayList<>();
        backtrack(1,n,k,ds,res);
        return res;
    }
    private void backtrack(int start,int end,int k,List<Integer> ds,List<List<Integer>> res){
        if(ds.size()==k){
            res.add(new ArrayList<>(ds));
            return;
        }

        for(int i=start;i<=end;i++){
            ds.add(i);
            backtrack(i+1,end,k,ds,res);
            ds.remove(ds.size()-1);
        }
    }
}