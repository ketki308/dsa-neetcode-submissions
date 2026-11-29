class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        // HashSet<Integer> set=new HashSet();

        // for(int num:nums){
        //     set.add(num);
        // }

        for(int i=0;i<nums.length-1;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]==nums[j] && Math.abs(i-j)<=k){
                    return true;
                }else if(nums[i]==nums[j] && Math.abs(i-j)>k){
                    return false;
                }
            }
        }
        return false;
    }
}