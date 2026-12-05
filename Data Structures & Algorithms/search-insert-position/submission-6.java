class Solution {
    public int searchInsert(int[] nums, int target) {
        int left=0,right=nums.length-1;
        int ans=0;
        while(left<=right){
            int mid=left+(right-left)/2;

            ans=nums[mid];

            if(ans<=target){
                left=mid+1;
            }else if(ans>target){
                right=mid-1;
            }else if(ans==target){
                return mid;
            }
        }
        return left;
    }
}