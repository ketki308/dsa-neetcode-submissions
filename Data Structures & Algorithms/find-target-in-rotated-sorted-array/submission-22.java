class Solution {
    public int search(int[] nums, int target) {
        int left=0,right=nums.length-1;

        while(left<=right){
            int mid=left+(right-left)/2;

            if(nums[mid]==target){
                return mid;
            }
            if(nums[mid]>nums[right] && target>nums[right]){
                right=mid-1;
            }else if(nums[mid]>nums[right] && target<nums[right]){
                left=mid+1;
            }else if(nums[mid]<nums[right] && target<nums[mid]){
                right=mid-1;
            }else if(nums[mid]<nums[left] && target>nums[right]){
                right=mid-1;
            }else if(nums[mid]<nums[left] && target<nums[left]){
                left=mid+1;
            }
            else{
                left=mid+1;
            }
        }
        return -1;
    }
}
