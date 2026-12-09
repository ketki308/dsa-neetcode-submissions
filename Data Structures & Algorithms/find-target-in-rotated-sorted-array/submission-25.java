class Solution {
    public int search(int[] nums, int target) {
        int left=0,right=nums.length-1;

        while(left<right){
            int mid=left+(right-left)/2;

            if(nums[mid]==target){
                return mid;
            }else if(nums[left]<nums[mid]){
                if(nums[mid]<target){
                    right=mid-1;
                }else{
                    left=mid;
                }
            }else{
                if(nums[mid]>target){
                    left=mid+1;
                }else{
                    right=mid;
                }
            }
        }
        return -1;
    }
}
