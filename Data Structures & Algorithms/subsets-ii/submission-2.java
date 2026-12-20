class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();

        backtrack(nums,res,ds,0);
        return res;
    }
    private void backtrack(int[] nums,List<List<Integer>> res,List<Integer> ds,int ind){
        res.add(new ArrayList<>(ds));

        // if(ind>=nums.length){
        //     res.add(new ArrayList<>(ds));
        //     return;

        // }

        for(int i=ind;i<nums.length;i++){

            if(i>ind && nums[i]==nums[i-1]) continue;

            ds.add(nums[i]);
            backtrack(nums,res,ds,i+1);
            ds.remove(ds.size()-1);
        }

    }
}
