class Solution {
    public int mySqrt(int x) {
        int ans=0;
        int left=0;
        int right=x;
        while(left<=right){
            int mid=left+(right-left)/2;


            if((long)(mid*mid)==x){
                return mid;
            }else if((long)(mid*mid)<x){
                left=mid+1;
                ans=mid;
            }else{
                right=mid-1;
            }
        }
        return ans;
    }
}