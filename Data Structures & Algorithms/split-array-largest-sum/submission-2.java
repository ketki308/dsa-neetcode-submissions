class Solution {
    public int splitArray(int[] nums, int k) {
        int left=0,right=0,ans=0;

        for(int num:nums){
            left=Math.max(left,num);
            right+=num;
        }

        while(left<=right){
            int mid=left+(right-left)/2;

            if(canSplit(nums,k,mid)){
                right=mid-1;
                ans=mid;
            }else{
                left=mid+1;
            }
        }
        return ans;
    }

    private boolean canSplit(int[] nums,int k,int largest){
        int cursum=0,subarray=1;

        for(int num:nums){
            cursum+=num;

            if(cursum>largest){
                subarray++;
                if(subarray>k) return false;
                cursum=num;
            }
        }
        return true;
    }
}