class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();
        boolean[] used=new boolean[nums.length];
        backtrack(nums,res,ds,used);
        return res;
    }
    private void backtrack(int[] nums,List<List<Integer>> res,List<Integer> ds,boolean[] used){

        if(ds.size()==nums.length){
            res.add(new ArrayList<>(ds));
            return;
        }

        for(int i=0;i<nums.length;i++){
            if(used[i]==true) continue;
            if(i>0 && nums[i]==nums[i-1] && !used[i-1]) continue;

            used[i]=true;
            ds.add(nums[i]);
            backtrack(nums,res,ds,used);
            ds.remove(ds.size()-1);
            used[i]=false;
        }
    }
}