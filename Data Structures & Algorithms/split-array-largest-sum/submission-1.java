class Solution {
    public int splitArray(int[] nums, int k) {
        int left=0,right=0,ans=0;

        for(int num:nums){
            left=Math.max(left,num);
            right+=num;
        }

        while(left<=right){
            int mid=left+(right-left)/2;

            if(cansplit(nums,k,mid)){
                right=mid-1;
                ans=mid;
            }else{
                left=mid+1;
            }
        }
        return ans;
    }
    private boolean cansplit(int[] nums,int k,int mid){
        int subarray=1,cursum=0;

        for(int num:nums){
            cursum+=num;
            if(cursum>mid){
                subarray++;
                if(subarray>k) return false;
                cursum=num;
            }

        }
        return true;
    }
}