class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();
        backtrack(nums,ds,res,0);
        return res;
    }
    private void backtrack(int[] nums,List<Integer> ds,List<List<Integer>> res,int ind){
        res.add(new ArrayList<>(ds));
        if(ind==nums.length){
            return;
        }

        for(int i=ind;i<nums.length;i++){
            ds.add(nums[i]);
            backtrack(nums,ds,res,i+1);
            ds.remove(ds.size()-1);
        }
    }
}
