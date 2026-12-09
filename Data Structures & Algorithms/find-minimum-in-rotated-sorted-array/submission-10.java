class Solution {
    public int findMin(int[] nums) {
        int left=0,right=nums.length-1;
        int ans=nums.length-1;
        while(left<right){
            int mid=left+(right-left)/2;

            if(nums[mid]>nums[right]){
                left=mid;
            }else{
                right=mid-1;
                ans=Math.min(ans,nums[mid]);
            }
        }
        return ans;
    }
}
