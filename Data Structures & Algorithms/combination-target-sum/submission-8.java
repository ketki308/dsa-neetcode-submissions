class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();
        backtrack(nums,target,res,ds,0);
        return res;
    }
    private void backtrack(int[] nums,int target,List<List<Integer>> res,List<Integer> ds,int ind){
        if(ind>=nums.length){
            return;
        }
        if(target==0){
            res.add(new ArrayList<>(ds));
            return;
        }

        
    
            if(nums[ind]<=target){
            ds.add(nums[ind]);
            backtrack(nums,target-nums[ind],res,ds,ind);
            ds.remove(ds.size()-1);
            }
        backtrack(nums,target,res,ds,ind+1);

    }
}
