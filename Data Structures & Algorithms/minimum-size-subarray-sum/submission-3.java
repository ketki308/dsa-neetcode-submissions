class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int sum=0;
        int left=0;
        int minvalue=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];

            while(sum>=target){
                minvalue=Math.min(minvalue,i-left+1);

                sum-=nums[left];
                left++;
            }
        }
        return minvalue==Integer.MAX_VALUE?0:minvalue;
    }
}