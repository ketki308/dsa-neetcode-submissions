class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();

        backtrack(nums,0,res,ds);
        return res;
    }
    private void backtrack(int[] nums,int index,List<List<Integer>> res,List<Integer> ds){

        
        res.add(new ArrayList<>(ds));
        

        for(int i=index;i<nums.length;i++){

            if(i>index && nums[i]==nums[i-1]) continue;
            ds.add(nums[i]);
            backtrack(nums,i+1,res,ds);
            ds.remove(ds.size()-1);
        }
    }
}
