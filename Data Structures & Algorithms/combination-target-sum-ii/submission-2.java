class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();
        backtrack(candidates,target,0,res,ds);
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

        for(int i=start;i<nums.length;i++){
            if(i>start && nums[i]==nums[i-1]){
                continue;
            }
            if(nums[start]>target) break;
            ds.add(nums[i]);
            backtrack(nums,target-nums[i],i+1,res,ds);
            ds.remove(ds.size()-1);
    
        }
        
    }
}