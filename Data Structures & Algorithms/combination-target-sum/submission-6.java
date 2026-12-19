class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();
        backtrack(nums,target,0,res,ds);
        return res;
    }
    private void backtrack(int[] nums,int target,int i,List<List<Integer>> res,List<Integer> ds){
        if(i>=nums.length){
            return;
        }
        if(target==0){
            res.add(new ArrayList<>(ds));
            return;
        }

        if(target>=nums[i]){
            ds.add(nums[i]);
            backtrack(nums,target-nums[i],i,res,ds);
            ds.remove(ds.size()-1);
        }
        backtrack(nums,target,i+1,res,ds);
    }
}
