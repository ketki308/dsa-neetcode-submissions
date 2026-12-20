class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res=new ArrayList<>();
        backtrack(res,"",0,0,n);
        return res;
    }
    private void backtrack(List<String> ds,String curr,int open,int close,int n){
        if(curr.length()==n*2){
            ds.add(curr);
            return;
        }

        if(open<n){
            backtrack(ds,curr+"(" ,open+1,close,n);
        }
        if(close<open){
            backtrack(ds,curr+")",open,close+1,n);
        }
    }
}
