class Solution {
    public int findMin(int[] nums) {
        int left=0,right=nums.length-1;
        int ans=0;

        while(left<right){
            int mid=left+(right-left)/2;

            if(nums[mid]<nums[right]){
                right=mid;
                ans=mid;
            }
            else{
                left=mid+1;
            }
        }
        return nums[left];
    }
}
