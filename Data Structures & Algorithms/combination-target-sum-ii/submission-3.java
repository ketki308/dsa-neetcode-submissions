class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();
        backtrack(candidates,target,0,res,ds);
        return res;
    }
    private void backtrack(int[] nums,int target,int i,List<List<Integer>> res,List<Integer> ds){
        

        if(target==0){
            res.add(new ArrayList<>(ds));
            return;
        }

        if(target<0 || i==nums.length){
            return;
        }

        for(int j=i;j<nums.length;j++){

            if(j>i && nums[j]==nums[j-1]) continue;

            if(target<nums[i]) break;
            ds.add(nums[j]);
            backtrack(nums,target-nums[j],j+1,res,ds);
            ds.remove(ds.size()-1);
        }
        // backtrack(nums,target,i+1,res,ds);
    }
}
