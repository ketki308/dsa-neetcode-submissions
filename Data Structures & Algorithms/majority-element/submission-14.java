class Solution {
    public int majorityElement(int[] nums) {
        int candi=0;
        int count=0;

        for(int num:nums){
            if(count==0){
                candi=num;
                count++;
            }
            else if(num==candi){
                count++;
            }
            else{
                count--;
            }
        }

        count=0;
        for(int num:nums){
            if(num==candi){
                count++;
            }
        }

        int ans=0;
        if(count>nums.length/2){
            ans=candi;
        } 

        return ans;
    }
}