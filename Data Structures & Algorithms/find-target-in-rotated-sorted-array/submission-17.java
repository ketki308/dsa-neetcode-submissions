class Solution {
    public int search(int[] nums, int target) {
        int left=0,right=nums.length-1;

        while(left<right){
            int mid=left+(right-left)/2;

            if(nums[mid]>nums[right]){
                if(target<nums[mid]){
                    left=mid+1;
                }else{
                    right=mid;
                }
            }else if(nums[mid]>nums[left]){
                if(target>nums[mid]){
                    right=mid-1;
                }else{
                    left=mid;
                }
            }else{ 
                return mid;
            }
        }
        return -1;
    }
}
