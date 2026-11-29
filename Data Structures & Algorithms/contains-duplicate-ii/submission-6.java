class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int i=0;
        int j=i+1;
        while(i<nums.length-1 && j<nums.length){
            if(nums[i]==nums[j] && Math.abs(i-j)>k){
                return false;
            }
            j++;
        }
        return true;
    }
}