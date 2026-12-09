class Solution {
    public int findMin(int[] nums) {
        int left=0,right=nums.length-1;
        int ans=nums[nums.length-1];
        while(left<right){
            int mid=left+(right-left)/2;

            if(nums[mid]>=nums[right]){
                left=mid+1;
            }else{
                right=mid;
                ans=nums[mid];
            }
        }
        return Math.min(ans,nums[left]);
    }
}
