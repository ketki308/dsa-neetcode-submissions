class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();
        backtrack(nums,target,0,res,ds);
        return res;
    }
    private void backtrack(int[] nums,int target,int start,List<List<Integer>> res,List<Integer> ds){
        if(target==0){
            res.add(new ArrayList<>(ds));
            return;
        }

        if(target<0 || start==nums.length){
            return;
        }

        if(nums[start]<=target){
            ds.add(nums[start]);
            backtrack(nums,target-nums[start],start,res,ds);
            ds.remove(ds.size()-1);
            if(target==0) res.add(ds);
        }


        backtrack(nums,target,start+1,res,ds);
    }
}
